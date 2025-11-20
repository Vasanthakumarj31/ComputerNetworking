import java.io.*;
import java.net.*;

public class SimpleEchoServer {
    public static void main(String[] args) {
        int port = 5000; // Server port

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started... Waiting for client...");

            Socket client = serverSocket.accept(); // Accept one client
            System.out.println("Client connected...");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true);

            String line;
            while ((line = in.readLine()) != null && !line.isEmpty()) {
                System.out.println("Received from client: " + line);
                out.println("Echo: " + line);

                if ("bye".equalsIgnoreCase(line)) {
                    System.out.println("Client requested disconnect.");
                    break;
                }
            }

            client.close();
            System.out.println("Server stopped.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
