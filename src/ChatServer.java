package src;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class ChatServer {

    public static void main(String[] args) throws Exception {
        
        if (args.length < 1) {
            System.out.println("Usage: java ChatServer <rmiregistry port>");
            return;
        }

        int port = Integer.parseInt(args[0]);
        
        ChatImpl me = new ChatImpl();
	    Chat chat_stub = (Chat) UnicastRemoteObject.exportObject(me, 0);
        
        Registry registry = LocateRegistry.getRegistry(port);
        registry.rebind("Chat", chat_stub);

        System.out.println("Chat server ready");

    }
}
