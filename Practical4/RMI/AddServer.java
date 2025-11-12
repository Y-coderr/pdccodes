package Practical4.RMI;

import java.rmi.*;
import java.rmi.server.*;

public class AddServer extends UnicastRemoteObject implements AddI {
    public AddServer() throws RemoteException {
        super();
    }

    public int add(int a, int b) {
        return (a + b);
    }
}
