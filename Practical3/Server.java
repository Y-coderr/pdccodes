package Practical3;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(5000);
            System.out.println("Server started. Waiting for client...");
            Socket s = ss.accept();
            System.out.println("Client connected!");
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            String clientMsg = in.readLine();
            System.out.println("Client says: " + clientMsg);
            // Example operation: Addition of digits of a given number
            int num = Integer.parseInt(clientMsg);
            int sum = 0;
            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }
            out.println("Sum of digits = " + sum);
            s.close();
            ss.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}