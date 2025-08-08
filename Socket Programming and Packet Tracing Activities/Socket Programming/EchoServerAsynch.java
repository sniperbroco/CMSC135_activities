import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class EchoServerAsynch {
    public static void main(String[] args) throws IOException {

        int portNumber = 8001;

        try (
                ServerSocket serverSocket = new ServerSocket(portNumber);
                Socket clientSocket = serverSocket.accept();
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                Scanner scanner = new Scanner(System.in)) {

            // Create a thread to read and print client messages
            Thread clientMessageThread = new Thread(() -> {
                try {
                    String clientMessage;
                    while ((clientMessage = in.readLine()) != null) {
                        System.out.println("\nClient: " + clientMessage);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            clientMessageThread.start();

            // Manually input and send messages to the client
            String serverMessage;
            while (true) {
                System.out.print("Server: ");
                serverMessage = scanner.nextLine();
                out.println(serverMessage);
                if ("bye".equals(serverMessage)) {
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println(
                    "Exception caught when trying to listen on port " + portNumber + " or listening for a connection");
            System.out.println(e.getMessage());
        }
    }
}
