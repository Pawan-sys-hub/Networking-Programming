// lets make a connection to the server 
import java.io.*;
import java.net.*;

public class serverconnection {
public static void main(String[] args) {
  try {
    Socket s = new Socket("localhost", 8080);
    System.out.println("Connected  server:" + s);
    DataInputStream din = new DataInputStream(s.getInputStream());
    DataOutputStream dout = new DataOutputStream(s.getOutputStream());
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      String s1;
      while (true) {
        s1 = br.readLine();
        dout.writeUTF(s1);
        dout.flush();
        String s2 = din.readUTF();
        System.out.println("Server says: Hello server  " + s2);
        if (s1.equals("stop")) {
          break;
        }
      }
  }
  catch (Exception e) {
    System.out.println(e);
  }
}
}
