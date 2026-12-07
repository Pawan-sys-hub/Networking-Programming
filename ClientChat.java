// Client side of the client-server chat (based on chapter 6 ClientChat)
// Run ServerChat.java first, then run this.

import java.net.*;

import java.io.*;

public class ClientChat {

    public static void main(String[] a) {

        try {

            Socket s = new Socket("localhost", 1234); // Socket() and Connect()

            System.out.println("Server Connected : " + s);

            DataInputStream din = new DataInputStream(s.getInputStream());

            DataOutputStream dout = new DataOutputStream(s.getOutputStream());

            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            String s1 = "";

            String s2 = "";

            do {

                System.out.print("Message to server: ");

                s1 = br.readLine(); // type message from keyboard

                dout.writeUTF(s1); // send message to server

                dout.flush();

                s2 = din.readUTF(); // read reply from server

                System.out.println("Server Message: " + s2);

            } while (!s1.equals("stop") && !s2.equals("stop"));

            System.out.println("Chat ended. Closing connection.....");

            din.close();

            dout.close();

            s.close();

        }

        catch (Exception e)

        {

            System.out.println(e);

        }
    }
}
