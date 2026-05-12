package Ex1_Bienvenue;

import java.io.*;
import java.net.*;


public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(12346);
            System.out.println("Serveur en attente de connexion...");

            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connecté.");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    clientSocket.getOutputStream(), true);

            out.println("Veuillez entrer votre nom :");

            String nom = in.readLine();

            out.println("Bienvenue " + nom + " !");

            clientSocket.close();
            serverSocket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}