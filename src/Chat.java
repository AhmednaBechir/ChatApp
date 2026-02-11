package src;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Chat extends Remote {
    void join(Chatter c) throws RemoteException;
    void leave(Chatter c) throws RemoteException;
    void sendMessage(Chatter c, String msg) throws RemoteException;
}
