package src;

import java.rmi.RemoteException;
import java.util.*;
import java.io.*;

public class ChatImpl implements Chat {

    private final Set<Chatter> chatters = new HashSet<>();
    private final List<String> history = new ArrayList<>();
    private static final String HISTORY_FILE = "chat_history.txt";

    public ChatImpl() {
        loadHistory();
    }

    @Override
    public synchronized void join(Chatter c) throws RemoteException {
        if (chatters.contains(c)) return;

        chatters.add(c);

        // Send history to new client
        for (String msg : history) {
            c.displayMessage(msg);
        }

        // Personal + broadcast
        c.displayMessage(">> You joined the chat");
        broadcast(">> " + c.getIdentifier() + " joined the chat", c);
    }

    @Override
    public synchronized void leave(Chatter c) throws RemoteException {
        if (!chatters.remove(c)) return;

        broadcast(">> " + c.getIdentifier() + " left the chat", c);
    }


    
    @Override
    public synchronized void sendMessage(Chatter sender, String msg) throws RemoteException {
        if (!chatters.contains(sender)) return;

        String fullMsg = sender.getIdentifier() + ": " + msg;
        history.add(fullMsg);
        persist(fullMsg);
        broadcast(fullMsg, sender);
    }



    private void broadcast(String msg, Chatter except) {
        Iterator<Chatter> it = chatters.iterator();
        while (it.hasNext()) {
            Chatter c = it.next();
            try {
                if (!c.equals(except)) {
                    c.displayMessage(msg);
                }
            } catch (RemoteException e) {
                it.remove(); // client crashed
            }
        }
    }



    private void loadHistory() {
        File f = new File(HISTORY_FILE);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                history.add(line);
            }
        } catch (IOException ignored) {}
    }

    private void persist(String msg) {
        try (FileWriter fw = new FileWriter(HISTORY_FILE, true)) {
            fw.write(msg + "\n");
        } catch (IOException ignored) {}
    }
}
