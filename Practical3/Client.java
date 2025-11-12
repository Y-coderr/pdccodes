package Practical3;

import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("localhost", 5000);
            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            System.out.print("Enter a number: ");
            String msg = userInput.readLine();
            out.println(msg);
            System.out.println("Server says: " + in.readLine());
            s.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
