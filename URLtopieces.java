// write a program that splits a URL into its components: protocol, host, port, path,  program should take a URL as http://www.pawan-pokharel.com.np:80

import java.net.URI;
import java.net.URL;

public class URLtopieces {
  public static void main(String[] args) throws Exception {
    URL url = URI.create("http://www.pawan-pokharel.com.np:80").toURL();
    System.out.println("Protocol: " + url.getProtocol());
    System.out.println("Host: " + url.getHost());
    System.out.println("Port: " + url.getPort());
    System.out.println("Path: " + url.getPath());
  }
}
