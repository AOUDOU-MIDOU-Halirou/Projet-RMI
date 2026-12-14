package ca.uqtr.annuaire.server.dao;

import ca.uqtr.annuaire.server.database.ConnexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class AdministrateurDAO {

    public String rechercherMotDePasseHash(
            String identifiant) throws SQLException {

        String sql = """
                SELECT mot_de_passe_hash
                FROM administrateur
                WHERE identifiant = ?
                """;

        try (Connection connexion = ConnexionBD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setString(1, identifiant);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString("mot_de_passe_hash");
                }
            }
        }

        return null;
    }

    // Ajouter un administrateur
    public boolean ajouterAdministrateur(
            String identifiant, String hash)
            throws SQLException {

        String sql = """
            INSERT INTO administrateur
            (identifiant, mot_de_passe_hash)
            VALUES (?, ?)
            """;

        try (Connection connexion = ConnexionBD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setString(1, identifiant);
            ps.setString(2, hash);

            return ps.executeUpdate() == 1;
        }
    }

}
