
import java.net.*;
import java.io.*;

public class ServerChat {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(1234);
        System.out.println("Server started. Waiting for client...");

        Socket s = ss.accept();
        System.out.println("Client connected!");

        DataInputStream din = new DataInputStream(s.getInputStream());
        DataOutputStream dout = new DataOutputStream(s.getOutputStream());
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String msg, reply;
        do {
            msg = din.readUTF();
            System.out.println("Client: " + msg);

            if (msg.equals("stop")) {
                dout.writeUTF("stop");
                break;
            }
            System.out.print("Reply: ");
            reply = br.readLine();
            dout.writeUTF(reply);
            dout.flush();
        } while (!reply.equals("stop"));
        System.out.println("Chat ended.");
        din.close();
        dout.close();
        s.close();
        ss.close();
    }
}
