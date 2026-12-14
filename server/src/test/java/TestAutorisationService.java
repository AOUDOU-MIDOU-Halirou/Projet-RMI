import ca.uqtr.annuaire.server.security.AutorisationService;
import ca.uqtr.annuaire.server.security.SessionManager;

public class TestAutorisationService {

    public static void main(String[] args)
            throws InterruptedException {

        SessionManager sessionManager =
                new SessionManager(3000);

        AutorisationService autorisationService =
                new AutorisationService(sessionManager);

        String token = sessionManager.creerSession();

        // Test 1 : token valide
        System.out.println("===== TOKEN VALIDE =====");

        testerAutorisation(autorisationService, token);

        // Test 2 : token inexistant
        System.out.println("\n===== TOKEN INVALIDE =====");

        testerAutorisation(autorisationService, "faux-token");

        // Test 3 : token absent
        System.out.println("\n===== TOKEN ABSENT =====");

        testerAutorisation(autorisationService, null);

        // Test 4 : token vide
        System.out.println("\n===== TOKEN VIDE =====");

        testerAutorisation(autorisationService, "");

        // Test 5 : token expiré
        Thread.sleep(4000);

        System.out.println("\n===== TOKEN EXPIRE =====");

        testerAutorisation(autorisationService, token);
    }

    private static void testerAutorisation(
            AutorisationService service, String token) {

        try {
            service.verifierAutorisation(token);

            System.out.println("Accès autorisé.");

        } catch (SecurityException e) {

            System.out.println(e.getMessage());
        }
    }
}
