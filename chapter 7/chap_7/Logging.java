import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Logging {

      private static final Logger logger = Logger.getLogger(Logging.class.getName());

    public static void main(String[] args) {
        setupLogger();
        try (ServerSocket serverSocket = new ServerSocket(1234)) {
            logger.info("Server started on port 1234");
            
    
            while (true) {
                Socket clientSocket = serverSocket.accept(); // Blocks until a client connects
                logger.info("Client connected: " + clientSocket.getInetAddress());

                // Handle the client connection (in a new thread or otherwise)
                // ...
            }
        } catch (IOException e) {
            logger.severe("Server error: " + e.getMessage());
        }
    }

    private static void setupLogger() {
        try {
            FileHandler fileHandler = new FileHandler("server.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
            logger.setLevel(Level.INFO);
        } catch (IOException e) {
            logger.severe("Failed to set up logger: " + e.getMessage());
        }
    }
}
