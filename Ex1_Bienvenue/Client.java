package Ex1_Bienvenue;

import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 12346);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            BufferedReader clavier = new BufferedReader(
                    new InputStreamReader(System.in));

            System.out.println(in.readLine());

            String nom = clavier.readLine();

            out.println(nom);

            //lire et afficher la réponse
            System.out.println(in.readLine());

            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}