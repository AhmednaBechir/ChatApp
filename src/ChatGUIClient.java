package src;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;


public class ChatGUIClient {

    private Chat chat;
    private ChatterGUIImpl me;
    private Chatter stub;

    private JFrame frame;
    private JTextArea area;
    private JTextField input;
    private String myName;

    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.out.println("Usage: java ChatGUIClient <host> <port> <name>");
            return;
        }
        String host = args[0];
        int port = Integer.parseInt(args[1]);
        String name = args[2];

        new ChatGUIClient().start(host, port, name);
    }

    private void start(String var1, int var2, String var3) throws Exception {
        this.buildUI(var3);

        this.frame.setVisible(true); 
        this.myName = var3;

        Registry var4 = LocateRegistry.getRegistry(var1, var2);
        this.chat = (Chat)var4.lookup("Chat");
        this.me = new ChatterGUIImpl(var3, this::appendMessageThreadSafe);
        this.stub = (Chatter)UnicastRemoteObject.exportObject(this.me, 0);
        this.chat.join(this.stub);
    }

    private void buildUI(String name) {
        frame = new JFrame("Z_CHAT - " + name);
        frame.setSize(650, 450);
        frame.setLocationRelativeTo(null);

        area = new JTextArea();
        area.setEditable(false);

        input = new JTextField();
        JButton sendBtn = new JButton("Send");

        Color lightPurple = new Color(230, 220, 255);
        area.setBackground(lightPurple);
        input.setBackground(Color.WHITE);
        frame.getContentPane().setBackground(lightPurple);

        sendBtn.addActionListener(e -> sendFromInput());
        input.addActionListener(e -> sendFromInput());

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(input, BorderLayout.CENTER);
        bottom.add(sendBtn, BorderLayout.EAST);

        frame.setLayout(new BorderLayout());
        frame.add(new JScrollPane(area), BorderLayout.CENTER);
        frame.add(bottom, BorderLayout.SOUTH);

        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                shutdown();
            }
        });
    }

    private void sendFromInput() {
        String text = input.getText().trim();
        if (text.isEmpty()) return;

        input.setText("");

        if (text.equalsIgnoreCase("/quit") || text.equalsIgnoreCase("/exit")) {
            shutdown();
            return;
        }

        try {
            chat.sendMessage(stub, text);
            appendMessageThreadSafe("Me: " + text);
        } catch (Exception ex) {
            appendMessageThreadSafe("!! Error sending message: " + ex.getMessage());
        }
    }

    private void appendMessageThreadSafe(String msg) {
        // Swing must be updated on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            area.append(msg + "\n");
            area.setCaretPosition(area.getDocument().getLength());
        });
    }

    private void shutdown() {
        try {
            if (chat != null && stub != null) {
                chat.leave(stub);
            }
        } catch (Exception ignored) {}

        try {
            if (me != null) {
                UnicastRemoteObject.unexportObject(me, true);
            }
        } catch (Exception ignored) {}

        if (frame != null) {
            frame.dispose();
        }
        System.exit(0);
    }
}
