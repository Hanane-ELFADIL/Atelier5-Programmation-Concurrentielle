package Ex3_Chat_multithreade;

import java.io.*;
import java.net.*;


public class ChatClient {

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
            out.println(clavier.readLine());

            Thread reception = new Thread(() -> {
                try {
                    String msg;
                    while ((msg = in.readLine()) != null) {
                        System.out.println(msg);
                    }
                } catch (IOException e) {
                    System.out.println("Connexion fermée.");
                }
            });

            reception.setDaemon(true);
            reception.start();

            String ligne;
            while ((ligne = clavier.readLine()) != null) {
                out.println(ligne);
                if (ligne.equalsIgnoreCase("/quit")) break;
            }

            socket.close();
            System.out.println("Déconnecté.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}