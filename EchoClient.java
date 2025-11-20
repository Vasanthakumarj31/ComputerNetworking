import java.io.*;
import java.net.*;


public class EchoClient{
    public static void main(String[] args) {
        try(ServerSocket sc = new ServerSocket(5000)){
            System.out.println("server connected...");
            Socket client = sc.accept();
            System.out.println("client connected....");
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter prin = new PrintWriter(client.getOutputStream(),true);
            String line;
            while ((line=in.readLine())!=null && !line.isEmpty()) {
                System.out.println("Received from client :"+line);
            }
            prin.println("HTTP/1.1 200 OK");
            prin.println("Content-type : text/html");
            prin.println();
            prin.println("<html><body><h1>hello welcome to the server<h1><body><h1>");
        }catch(IOException e){
            System.out.println(e);
        }

    }
}
