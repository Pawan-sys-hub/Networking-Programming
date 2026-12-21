// program for telnet 
import java.net.*;
import java.io.*;

import java.util.Scanner;
public class telnet {
    public static void main(String[] args) {
        try ( Socket sc = new Socket("time.nist.gov", 13);
              Scanner scanner = new Scanner(sc.getInputStream())) {
            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
