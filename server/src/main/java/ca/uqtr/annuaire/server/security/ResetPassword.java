package ca.uqtr.annuaire.server.security;

import ca.uqtr.annuaire.server.database.ConnexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ResetPassword {

    public static void main(String[] args) {

        String motDePasse = System.getenv("ADMIN_PASSWORD");

        if (motDePasse == null || motDePasse.isBlank()) {
            System.out.println("ADMIN_PASSWORD non configuré.");
            return;
        }

        String hash = PassWordUtils.hacherMotDePasse(motDePasse);

        String sql = """
                UPDATE administrateur
                SET mot_de_passe_hash = ?
                WHERE identifiant = ?
                """;

        try (Connection connexion = ConnexionBD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setString(1, hash);
            ps.setString(2, "admin");

            int resultat = ps.executeUpdate();

            if (resultat > 0) {
                System.out.println("Mot de passe réinitialisé avec succès.");
            } else {
                System.out.println("Administrateur introuvable.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
