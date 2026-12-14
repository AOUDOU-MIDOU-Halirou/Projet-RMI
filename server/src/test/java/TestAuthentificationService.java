import ca.uqtr.annuaire.server.security.AuthentificationService;

import java.sql.SQLException;

public class TestAuthentificationService {

    public static void main(String[] args) throws SQLException {

        AuthentificationService service =
                new AuthentificationService();

        String motDePasse = System.getenv("ADMIN_PASSWORD");

        if (motDePasse == null || motDePasse.isBlank()) {
            System.err.println("ADMIN_PASSWORD est absente.");
            return;
        }

        // Test 1 : Identifiants corrects
        System.out.println("===== AUTHENTIFICATION CORRECTE =====");

        System.out.println("Résultat : " +
                service.authentifier("admin", motDePasse));


        // Test 2 : Mot de passe incorrect
        System.out.println("\n===== MOT DE PASSE INCORRECT =====");

        System.out.println("Résultat : " +
                service.authentifier("admin", "Incorrect123!"));


        // Test 3 : Administrateur inexistant
        System.out.println("\n===== ADMINISTRATEUR INEXISTANT =====");

        System.out.println("Résultat : " +
                service.authentifier("inconnu", motDePasse));


        // Test 4 : Identifiant vide
        System.out.println("\n===== IDENTIFIANT VIDE =====");

        System.out.println("Résultat : " +
                service.authentifier("", motDePasse));


        // Test 5 : Mot de passe vide
        System.out.println("\n===== MOT DE PASSE VIDE =====");

        System.out.println("Résultat : " +
                service.authentifier("admin", ""));


        // Test 6 : Tentative d'injection SQL
        System.out.println("\n===== INJECTION SQL =====");

        System.out.println("Résultat : " +
                service.authentifier("' OR '1'='1", motDePasse));
    }
}
