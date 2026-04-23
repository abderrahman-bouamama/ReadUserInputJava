import java.io.*;

public class ReadUserInput {
    public static void main(String[] args) {
        
        System.out.println("Début de l'enregistrement. Tapez 'quitter' pour arrêter.");

        // Le try-with-resources instancie les flux et garantit leur fermeture automatique (close)
        // InputStreamReader fait le pont entre le flux d'octets (System.in) et le flux de caractères (BufferedReader)
        try (
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            PrintWriter writer = new PrintWriter(new FileWriter("journal.log", true))
        ) {
            String ligne;
            
            // Boucle infinie, on en sortira uniquement avec le 'break'
            while (true) {
                ligne = reader.readLine(); // On lit l'entrée utilisateur
                
                // equalsIgnoreCase permet d'accepter "quitter", "QUITTER", ou "Quitter"
                if (ligne.equalsIgnoreCase("quitter")) {
                    break; 
                }
                
                writer.println(ligne); // Écrit la ligne et ajoute un saut de ligne automatique
                writer.flush();        // Force la JVM à pousser les données de la RAM vers le disque
            }
            
            System.out.println("Terminé. Le fichier a été sauvegardé.");

        } catch (IOException e) { // Capture spécifique et obligatoire
            System.err.println("Erreur d'entrée/sortie : " + e.getMessage());
        }
    }
}