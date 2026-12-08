// Read the HTML of a web page using URL.openStream()
import java.io.InputStream;
import java.net.URI;
import java.net.URL;

public class OpenStream {
  public static void main(String[] args) throws Exception {
    URL u = URI.create("http://www.google.com").toURL();

    // try-with-resources closes the stream automatically at the end
    try (InputStream is = u.openStream()) {
      int c;
      while ((c = is.read()) != -1) {
        System.out.write(c);
      }
      is.close();
    }
  }
}
