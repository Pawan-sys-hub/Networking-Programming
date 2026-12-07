

import java.net.*;

import java.io.*;

public class ServerChat {
    public static void main(String[] a) {

        try {

            System.out.println("Server START......");

            ServerSocket ss = new ServerSocket(1234); // Socket() and Bind() port

            Socket s = ss.accept(); // listen() and accept()

            System.out.println("Client Accepted and Connected.....");

            DataInputStream din = new DataInputStream(s.getInputStream());

            DataOutputStream dout = new DataOutputStream(s.getOutputStream());

            String str = " ";

            do {

                str = din.readUTF();

                System.out.println("Client Message: " + str);

                dout.writeUTF("Your message is: " + str);

                dout.flush();

            } while (!str.equals("stop"));

        } catch (Exception e) {
            System.out.println(e);
        }

    }
}
