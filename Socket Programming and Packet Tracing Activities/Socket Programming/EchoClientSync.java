import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

public class EchoClientSync {
    public static void main(String[] args) throws IOException {

        String hostName = "172.16.6.161";
        int portNumber = 8002;

        try (
                Socket echoSocket = new Socket(hostName, portNumber);
                PrintWriter out = new PrintWriter(echoSocket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(echoSocket.getInputStream()));
                BufferedReader stdIn = new BufferedReader(
                        new InputStreamReader(System.in));) {

            String userInput;
            String serverResponse;

            while (true) {
                // Read user input and send it to the server
                userInput = stdIn.readLine();
                out.println(userInput);

                // Exit the loop if the user enters "bye"
                if ("bye".equals(userInput)) {
                    break;
                }

                // Receive and print the server's response
                serverResponse = in.readLine();
                System.out.println("Server: " + serverResponse);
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
