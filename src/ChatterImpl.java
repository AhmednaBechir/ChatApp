package src;

import java.rmi.RemoteException;

public class ChatterImpl implements Chatter {

    private final String name;

    public ChatterImpl(String name) {
        this.name = name;
    }

    @Override
    public String getIdentifier() throws RemoteException {
        return name;
    }

    @Override
    public synchronized void displayMessage(String msg) throws RemoteException {
        System.out.println(msg);
    }
}
