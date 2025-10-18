package serverPackage;
import operationPackage.Operation;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        System.out.println("Serveur en attente de connexion sur le port 1234...");
        try (ServerSocket serverSocket = new ServerSocket(1234);
             Socket clientSocket = serverSocket.accept();
             ObjectInputStream in = new ObjectInputStream(clientSocket.getInputStream());
             ObjectOutputStream out = new ObjectOutputStream(clientSocket.getOutputStream())) {
            System.out.println("Un client est connecté !");
            while (true) {
                Object obj = in.readObject();
                if (obj == null) break;
                if (obj instanceof Operation) {
                    Operation op = (Operation) obj;
                    System.out.println("Opération reçue : " + op);
                    double resultat = calculer(op);
                    out.writeObject(resultat);
                    out.flush();
                    System.out.println("Résultat envoyé : " + resultat);
                } else {
                    System.out.println("Objet inconnu reçu, arrêt du serveur.");
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erreur serveur : " + e.getMessage());
        }

        System.out.println("Serveur fermé.");
    }

    private static double calculer(Operation op) {
        double op1 = op.getOperande1();
        double op2 = op.getOperande2();
        String operateur = op.getOperateur();
        switch (operateur) {
            case "+": return op1 + op2;
            case "-": return op1 - op2;
            case "*": return op1 * op2;
            case "/": return (op2 != 0) ? op1 / op2 : Double.NaN;
            default: return Double.NaN;
        }
    }
}