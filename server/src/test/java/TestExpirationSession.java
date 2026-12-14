import ca.uqtr.annuaire.server.security.SessionManager;

public class TestExpirationSession {

    public static void main(String[] args)
            throws InterruptedException {

        SessionManager sessionManager =
                new SessionManager(300);

        String token = sessionManager.creerSession();

        System.out.println("===== AVANT EXPIRATION =====");

        System.out.println("Session valide : " +
                sessionManager.sessionValide(token));

        System.out.println("\nAttente de 4 secondes...");

        Thread.sleep(4000);

        System.out.println("\n===== APRES EXPIRATION =====");

        System.out.println("Session valide : " +
                sessionManager.sessionValide(token));
    }
}
