import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;

public class EchoClientAsynch {
    public static void main(String[] args) throws IOException {

        String hostName = "172.16.6.161"; // server's IP or hostname
        int portNumber = 8001;

        try (
                Socket echoSocket = new Socket(hostName, portNumber);
                PrintWriter out = new PrintWriter(echoSocket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(echoSocket.getInputStream()));
                BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in))) {

            String userInput;

            // Create a thread to read and print server responses
            Thread serverResponseThread = new Thread(() -> {
                try {
                    String serverResponse;
                    while ((serverResponse = in.readLine()) != null) {
                        System.out.println("Server: " + serverResponse);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            serverResponseThread.start();

            // Read and send user input to the server
            while ((userInput = stdIn.readLine()) != null) {
                System.out.print("Client: ");
                out.println(userInput);
                if ("bye".equals(userInput)) {
                    break;
                }
            }

        } catch (UnknownHostException e) {
            System.err.println("Don't know about host " + hostName);
            System.exit(1);
        } catch (IOException e) {
            System.err.println("Couldn't get I/O for the connection to " + hostName);
            System.exit(1);
        }
    }
}
