import ca.uqtr.annuaire.server.dao.AdministrateurDAO;
import ca.uqtr.annuaire.server.security.PassWordUtils;

import java.sql.SQLException;

public class TestAdministrateurDAO {

    public static void main(String[] args)
            throws SQLException {

        AdministrateurDAO dao = new AdministrateurDAO();

        String identifiant = "admin";

        String motDePasse = System.getenv("ADMIN_PASSWORD");

        if (motDePasse == null || motDePasse.isBlank()) {
            System.err.println("ADMIN_PASSWORD est absente.");
            return;
        }

        // Vérifier si le compte existe déjà
        if (dao.rechercherMotDePasseHash(identifiant) != null) {
            System.out.println("Cet administrateur existe déjà.");
            return;
        }

        // Hachage du mot de passe
        String hash = PassWordUtils.hacherMotDePasse(motDePasse);

        // Insertion dans MySQL
        boolean resultat = dao.ajouterAdministrateur(
                identifiant, hash
        );

        System.out.println("===== CREATION ADMINISTRATEUR =====");
        System.out.println("Identifiant : " + identifiant);
        System.out.println("Création réussie : " + resultat);
    }
}
