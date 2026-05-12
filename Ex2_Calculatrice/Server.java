package Ex2_Calculatrice;

import java.io.*;
import java.net.*;



public class Server {

    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(12346);
            System.out.println("Serveur calculatrice démarré sur le port 12346...");

            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connecté.");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(
                    clientSocket.getOutputStream(), true);

            out.println("Entrez une opération (ex: 5 + 3) :");

            String operation = in.readLine();

            if (operation == null || operation.trim().isEmpty()) {
                out.println("Erreur : aucune opération recue.");
            } else {
                String[] parts = operation.trim().split("\\s*([+\\-*/])\\s*");
                String op = operation.trim().replaceAll("[0-9.\\s]", "").trim();

                if (parts.length != 2) {
                    out.println("Erreur : format invalide. Exemple : 5 + 3");
                } else {
                    try {
                        double a = Double.parseDouble(parts[0].trim());
                        double b = Double.parseDouble(parts[1].trim());
                        String resultat;

                        switch (op) {
                            case "+":
                                resultat = formatResult(a + b);
                                break;
                            case "-":
                                resultat = formatResult(a - b);
                                break;
                            case "*":
                                resultat = formatResult(a * b);
                                break;
                            case "/":
                                if (b == 0) {
                                    resultat = "Erreur : division par zéro !";
                                } else {
                                    resultat = formatResult(a / b);
                                }
                                break;
                            default:
                                resultat = "Erreur : opérateur '" + op
                                        + "' non supporté. Utilisez + - * /";
                        }

                        System.out.println("Opération : " + operation
                                + " → " + resultat);
                        out.println("Résultat : " + resultat);

                    } catch (NumberFormatException e) {
                        out.println("Erreur : nombres invalides dans l'opération.");
                    }
                }
            }

            clientSocket.close();
            serverSocket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static String formatResult(double val) {
        if (val == (long) val) {
            return String.valueOf((long) val);
        }
        return String.valueOf(val);
    }
}