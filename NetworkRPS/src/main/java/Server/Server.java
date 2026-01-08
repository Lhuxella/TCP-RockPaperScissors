package Server;

import java.awt.print.PrinterAbortException;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

public class Server {

    public static void main (String[] args)
    {
        try (ServerSocket serverSocket = new ServerSocket(5000)){

            try (Socket socket = serverSocket.accept())
            {

            System.out.println("Server accepts client connection");

            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(),true);

            while (true){
                String winStatus = "...";

                String selection = input.readLine().replaceAll("\\s+","");
                System.out.println("Received: " + selection);

                if (selection.equals("exit")){
                    break;
                }
                else
                {
                    int serverResponse = (int)Math.round(Math.random() * 2);
                    System.out.println(serverResponse);

                    winStatus = winLoseCalc(serverResponse, selection);


                }

                output.println(winStatus);
            }

}
        } catch (IOException e) {
            System.out.println("Server exception: " + e);;
        }
    }

    public static String winLoseCalc(int serverResponse, String selection)
    {
        Map<Integer, String> serverRPS = new HashMap<>(2);
        serverRPS.put(0,"rock");
        serverRPS.put(1,"paper");
        serverRPS.put(2,"scissors");

        String serverSelection = serverRPS.get(serverResponse);

        if (serverSelection.equals("rock"))
        {
            if (selection.equals("rock")){return "[Server]: " + "Draw," + " Server chose: " + serverSelection;}
            else if (selection.equals("paper")){return "[Server]: " + "Win, " + " Server chose: " + serverSelection;}
            else if (selection.equals("scissors")){return "[Server]: " + "Lose," + " Server chose: " + serverSelection;}
        }

        if (serverSelection.equals("paper"))
        {
            if (selection.equals("rock")){return "[Server]: " + "Lose," + " Server chose: " + serverSelection;}
            else if (selection.equals("paper")){return "[Server]: " + "Draw," + " Server chose: " + serverSelection;}
            else if (selection.equals("scissors")){return "[Server]: " + "Win,"+ " Server chose: " + serverSelection;}
        }

        if (serverSelection.equals("scissors"))
        {
            if (selection.equals("rock")){return "[Server]: " + "Win," + " Server chose: " + serverSelection;}
            else if (selection.equals("paper")){return "[Server]: " + "Lose," + " Server chose: " + serverSelection;}
            else if (selection.equals("scissors")){return "[Server]: " + "Draw," + " Server chose: " + serverSelection;}
        }
        return "ERROR in selection";
    }
}
