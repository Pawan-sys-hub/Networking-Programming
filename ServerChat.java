// Server side of the client-server chat (based on chapter 7 ServerChat)
// Run this first, then run ClientChat.java in another terminal.

import java.net.*;

import java.io.*;

public class ServerChat {

    public static void main(String[] a) {

        try {

            System.out.println("Server START......");

            ServerSocket ss = new ServerSocket(1234); // Socket() and Bind() port

            System.out.println("Waiting for client on port 1234.....");

            Socket s = ss.accept(); // listen() and accept()

            System.out.println("Client Accepted and Connected : " + s);

            DataInputStream din = new DataInputStream(s.getInputStream());

            DataOutputStream dout = new DataOutputStream(s.getOutputStream());

            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            String str = "";

            String reply = "";

            do {

                str = din.readUTF(); // read message from client

                System.out.println("Client Message: " + str);

                if (str.equals("stop")) {

                    dout.writeUTF("stop"); // tell client the chat is over

                    dout.flush();

                    break;
                }

                System.out.print("Reply to client: ");

                reply = br.readLine(); // type reply from keyboard

                dout.writeUTF(reply); // send reply to client

                dout.flush();

            } while (!reply.equals("stop"));

            System.out.println("Chat ended. Closing connection.....");

            din.close();

            dout.close();

            s.close();

            ss.close();

        }

        catch (Exception e)

        {

            System.out.println(e);

        }
    }
}
