package Ex3_Chat_multithreade;

import java.io.*;
import java.net.*;


public class ClientHandler implements Runnable {

    private Socket socket;
    private String pseudo;
    private PrintWriter out;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(
                    socket.getOutputStream(), true);

            out.println("Entrez votre pseudo :");
            pseudo = in.readLine();

            ChatServer.clients.add(out);

            ChatServer.broadcast("[Serveur] " + pseudo + " a rejoint le chat.");

            String message;
            while ((message = in.readLine()) != null) {

                if (message.equalsIgnoreCase("/quit")) {
                    break; 
                }

                ChatServer.broadcast("[" + pseudo + "] " + message);
            }

        } catch (IOException e) {
            System.out.println(pseudo + " déconnecté.");
        } finally {
            if (out != null) ChatServer.clients.remove(out);
            ChatServer.broadcast("[Serveur] " + pseudo + " a quitté le chat.");
            try { socket.close(); } catch (IOException e) {}
        }
    }
}