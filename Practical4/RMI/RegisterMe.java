package Practical4.RMI;

import java.rmi.*;

public class RegisterMe {
    public static void main(String args[]) {
        try {
            AddServer obj = new AddServer();
            Naming.rebind("add", obj);
            System.out.println("Registered successfully!");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
