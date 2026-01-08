package Client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Client {

    public static void main (String[] args)
    {
        try (Socket socket = new Socket("localhost", 5000);) {

            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
            Scanner scan = new Scanner(System.in);

            String userInput = "";
            String response;

            while (!userInput.equals("exit"))
            {
                System.out.println("Enter [Rock] [Paper] [Scissors] [Exit]");
                System.out.print("Selections: ");
                userInput = scan.nextLine();
                userInput = userInput.toLowerCase();

                if ( userInput.equals("exit"))
                {
                    break;
                }
                else
                {
                    output.println(userInput);

                    response = input.readLine();
                    System.out.println(response);
                    System.out.println();

                }
            }



        } catch (IOException e) {
            System.out.println("Client error: " + e);;
        } finally {
            System.out.println("Client Disconnected");
        }
    }
}
