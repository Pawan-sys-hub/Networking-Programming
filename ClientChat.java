
import java.net.*;
import java.io.*;

public class ClientChat {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 1234);
        System.out.println("Server connected!");

        DataInputStream din = new DataInputStream(s.getInputStream());
        DataOutputStream dout = new DataOutputStream(s.getOutputStream());
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String msg, reply;
        do {
            System.out.print("Message to server: ");
            msg = br.readLine();
            dout.writeUTF(msg);
            dout.flush();

            reply = din.readUTF();
            System.out.println("Server: " + reply);
        } while (!msg.equals("stop") && !reply.equals("stop"));

        System.out.println("Chat ended.");
        din.close();
        dout.close();
        s.close();
    }
}
