import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;

public class Server {
    
    public void run() throws IOException {
    int port = 8010;
    ServerSocket serverSocket = new ServerSocket(port);
    System.out.println("Server is listening on port: " + port);

    while (true) {
        Socket acceptedConnection = serverSocket.accept();
        System.out.println("Connected to " + acceptedConnection.getRemoteSocketAddress());

        PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream(), true);
        BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));

        String message = fromClient.readLine();
        System.out.println("Client says: " + message);
        toClient.println("Hello from Server");

        acceptedConnection.close();
    }
}


    public static void main(String[] args){
        Server server = new Server();
        try{
            server.run();
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }

}
