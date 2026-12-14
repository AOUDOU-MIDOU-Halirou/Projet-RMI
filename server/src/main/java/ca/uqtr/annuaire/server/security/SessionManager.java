package ca.uqtr.annuaire.server.security;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class SessionManager {

    private final Map<String, Instant> sessions =
            new ConcurrentHashMap<>();

    private static final Duration DUREE_SESSION =
            Duration.ofMinutes(30);

    // Créer une session
    public String creerSession() {

        String token = UUID.randomUUID().toString();

        Instant expiration =
                Instant.now().plus(DUREE_SESSION);

        sessions.put(token, expiration);

        return token;
    }

    // Vérifier la validité d'une session
    public boolean sessionValide(String token) {

        if (token == null || token.isBlank()) {
            return false;
        }

        Instant expiration = sessions.get(token);

        if (expiration == null) {
            return false;
        }

        if (!Instant.now().isBefore(expiration)) {
            sessions.remove(token);
            return false;
        }

        return true;
    }

    // Fermer une session
    public void fermerSession(String token) {

        if (token != null) {
            sessions.remove(token);
        }
    }

    private final long dureeSession;

    // Constructeur utilisé normalement
    public SessionManager() {
        this(30 * 60 * 1000L);
    }

    // Constructeur utilisé notamment pour les tests
    public SessionManager(long dureeSession) {
        if (dureeSession <= 0) {
            throw new IllegalArgumentException(
                    "La durée doit être positive."
            );
        }

        this.dureeSession = dureeSession;
    }
}
