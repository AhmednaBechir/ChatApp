package src;

import java.rmi.RemoteException;
import java.util.function.Consumer;

public class ChatterGUIImpl implements Chatter {
    private final String name;
    private final Consumer<String> onMessage;

    public ChatterGUIImpl(String name, Consumer<String> onMessage) {
        this.name = name;
        this.onMessage = onMessage;
    }

    @Override
    public String getIdentifier() throws RemoteException {
        return name;
    }

    @Override
    public void displayMessage(String msg) throws RemoteException {
        onMessage.accept(msg);
    }
}
