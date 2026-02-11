package src;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.Scanner;

public class ChatClient {

    public static void main(String[] args) throws Exception {

        if (args.length < 3) {
            System.out.println("Usage: java ChatClient <host> <port> <name>");
            return;
        }

        String host = args[0];
        int port = Integer.parseInt(args[1]);
        String name = args[2];

        Registry registry = LocateRegistry.getRegistry(host, port);
        Chat chat = (Chat) registry.lookup("Chat");

        ChatterImpl me = new ChatterImpl(name);
        Chatter stub = (Chatter) UnicastRemoteObject.exportObject(me, 0);

        chat.join(stub);

        Scanner sc = new Scanner(System.in);
        while (true) {
            String line = sc.nextLine();

            if (line.equals("quit") || line.equals("exit") || line.equals("leave")) {
                chat.leave(stub);
                break;
            }

            chat.sendMessage(stub, line);
        }

        sc.close();
        UnicastRemoteObject.unexportObject(me, true);
    }
}
