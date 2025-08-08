import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class EchoServerSync {
    public static void main(String[] args) throws IOException {

        int portNumber = 8002;

        try (
                ServerSocket serverSocket = new ServerSocket(portNumber);
                Socket clientSocket = serverSocket.accept();
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(clientSocket.getInputStream()));) {

            String inputLine;
            String ResponseToClient;

            while (true) {
                // Read the client's message
                inputLine = in.readLine();

                // Exit the loop if the client sends "bye"
                if ("bye".equals(inputLine)) {
                    break;
                }

                // Print the client's message
                System.out.println("Client: " + inputLine);

                // Read a message from the server console
                BufferedReader serverConsole = new BufferedReader(new InputStreamReader(System.in));
                ResponseToClient = serverConsole.readLine();

                // Send the server's response to the client
                out.println(ResponseToClient);
            }

        } catch (IOException e) {
            System.out.println("Exception caught when trying to listen on port "
                    + portNumber + " or listening for a connection");
            System.out.println(e.getMessage());
        }
    }
}
