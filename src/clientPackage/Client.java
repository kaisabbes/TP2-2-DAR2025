package clientPackage;
import operationPackage.Operation;
import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 1234);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
             Scanner scanner = new Scanner(System.in)) {
            System.out.println("Je suis un client connecté !");
            while (true) {
                System.out.print("Entrez la première opérande (ou 'exit' pour quitter) : ");
                String input = scanner.nextLine();
                if (input.equalsIgnoreCase("exit")) break;
                double op1 = Double.parseDouble(input);
                System.out.print("Entrez l’opérateur (+, -, *, /) : ");
                String operateur = scanner.nextLine();
                System.out.print("Entrez la deuxième opérande : ");
                double op2 = Double.parseDouble(scanner.nextLine());
                Operation operation = new Operation(op1, operateur, op2);
                out.writeObject(operation);
                out.flush();
                Object response = in.readObject();
                if (response instanceof Double) {
                    double resultat = (Double) response;
                    System.out.println("Résultat reçu du serveur : " + resultat);
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erreur client : " + e.getMessage());
        }

        System.out.println("Connexion fermée.");
    }
}