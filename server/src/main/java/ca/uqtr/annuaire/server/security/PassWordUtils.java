package ca.uqtr.annuaire.server.security;
import org.mindrot.jbcrypt.BCrypt;
public final class PassWordUtils {

    private PassWordUtils() {
    }

    // Hacher un mot de passe
    public static String hacherMotDePasse(
            String motDePasse) {

        return BCrypt.hashpw(
                motDePasse,
                BCrypt.gensalt(12)
        );
    }

    // Vérifier un mot de passe
    public static boolean verifierMotDePasse(
            String motDePasse, String hash) {

        if (motDePasse == null || hash == null) {
            return false;
        }

        return BCrypt.checkpw(motDePasse, hash);
    }
}
