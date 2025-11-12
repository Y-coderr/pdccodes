package Practical4.RMI;

import java.rmi.*;

public class AddClient {
    public static void main(String args[]) {
        try {
            AddI obj = (AddI) Naming.lookup("rmi://localhost/add");
            int a = 10, b = 20;
            int result = obj.add(a, b);
            System.out.println("Addition of two numbers: " + result);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}