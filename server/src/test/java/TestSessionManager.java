import ca.uqtr.annuaire.server.security.SessionManager;

public class TestSessionManager {

    public static void main(String[] args) {

        SessionManager sessionManager = new SessionManager();

        // Test 1 : Création d'une session
        System.out.println("===== CREATION SESSION =====");

        String token = sessionManager.creerSession();

        System.out.println("Token : " + token);


        // Test 2 : Vérification d'une session valide
        System.out.println("\n===== SESSION VALIDE =====");

        System.out.println("Résultat : " +
                sessionManager.sessionValide(token));


        // Test 3 : Vérification d'un faux token
        System.out.println("\n===== FAUX TOKEN =====");

        System.out.println("Résultat : " +
                sessionManager.sessionValide("faux-token"));


        // Test 4 : Vérification d'un token null
        System.out.println("\n===== TOKEN NULL =====");

        System.out.println("Résultat : " +
                sessionManager.sessionValide(null));


        // Test 5 : Vérification d'un token vide
        System.out.println("\n===== TOKEN VIDE =====");

        System.out.println("Résultat : " +
                sessionManager.sessionValide(""));


        // Test 6 : Création d'une deuxième session
        System.out.println("\n===== TOKENS DIFFERENTS =====");

        String token2 = sessionManager.creerSession();

        System.out.println("Résultat : " +
                !token.equals(token2));


        // Test 7 : Fermeture de la première session
        System.out.println("\n===== FERMETURE SESSION =====");

        sessionManager.fermerSession(token);

        System.out.println("Session valide : " +
                sessionManager.sessionValide(token));


        // Test 8 : Vérification de la deuxième session
        System.out.println("\n===== DEUXIEME SESSION =====");

        System.out.println("Session valide : " +
                sessionManager.sessionValide(token2));
    }
}
