package ca.uqtr.annuaire.server.security;

public class AutorisationService {
    private final SessionManager sessionManager;

    public AutorisationService(SessionManager sessionManager) {
        this.sessionManager = sessionManager;
    }

    public void verifierAutorisation(String token) {

        if (token == null || token.isBlank()) {
            throw new SecurityException(
                    "Accès refusé : authentification requise."
            );
        }

        if (!sessionManager.sessionValide(token)) {
            throw new SecurityException(
                    "Accès refusé : session invalide ou expirée."
            );
        }
    }
}
