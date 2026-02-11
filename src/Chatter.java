package src;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Chatter extends Remote {
    String getIdentifier() throws RemoteException;
    void displayMessage(String msg) throws RemoteException;
}
