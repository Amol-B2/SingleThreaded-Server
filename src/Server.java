import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class Server
{

    public void run() throws IOException
    {
        int port=8010;
        ServerSocket socket = new ServerSocket(port);
        socket.setSoTimeout(10000);
        while(true)
        {
            try
            {
                System.out.println("server is listening on port" + port);
                Socket acceptConnection = socket.accept();
                System.out.println("connection accepted from client" + acceptConnection.getRemoteSocketAddress());
                PrintWriter toClient = new PrintWriter(acceptConnection.getOutputStream());
                BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptConnection.getInputStream()));
                toClient.println("Hello from the server");
                toClient.close();
                fromClient.close();
                acceptConnection.close();
            } catch (SocketTimeoutException ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args)
    {
        Server server = new Server();
        try{
            server.run();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
