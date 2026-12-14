package ca.uqtr.annuaire.server.dao;
import ca.uqtr.annuaire.common.model.Categorie;
import ca.uqtr.annuaire.common.dto.MembreDTO;
import ca.uqtr.annuaire.server.database.ConnexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;
import ca.uqtr.annuaire.common.model.Membre;
import ca.uqtr.annuaire.common.model.Etudiant;
import ca.uqtr.annuaire.common.model.Professeur;

public class MembreDAO {

        // 1. Lister les membres par catégorie
        public List<MembreDTO> listerParCategorie(
                Categorie categorie) throws SQLException {

            List<MembreDTO> membres = new ArrayList<>();

            String sql = """
                SELECT * FROM membre
                WHERE categorie = ?
                """;

            try (Connection connexion = ConnexionBD.getConnection();
                 PreparedStatement ps = connexion.prepareStatement(sql)) {

                ps.setString(1, categorie.name());

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {
                        membres.add(convertirMembre(rs));
                    }
                }
            }

            return membres;
        }

        // Conversion d'une ligne SQL en objet
        private MembreDTO convertirMembre(ResultSet rs)
                throws SQLException {

            return new MembreDTO(
                    rs.getInt("id_membre"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    Categorie.valueOf(rs.getString("categorie")),
                    rs.getString("matricule"),
                    rs.getString("courriel"),
                    rs.getString("telephone"),
                    rs.getString("domaine"),
                    rs.getBoolean("liste_rouge")
            );
        }

    // 2. Lister les professeurs par domaine
    public List<MembreDTO> listerProfesseursParDomaine(
            String domaine) throws SQLException {

        List<MembreDTO> membres = new ArrayList<>();

        String sql = """
            SELECT * FROM membre
            WHERE categorie = 'PROFESSEUR'
            AND domaine = ?
            """;

        try (Connection connexion = ConnexionBD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setString(1, domaine);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    membres.add(convertirMembre(rs));
                }
            }
        }

        return membres;
    }

    // 3. Rechercher un membre
    public List<MembreDTO> rechercherMembre(
            String motCle) throws SQLException {

        List<MembreDTO> membres = new ArrayList<>();

        String sql = """
            SELECT * FROM membre
            WHERE nom LIKE ?
            OR prenom LIKE ?
            """;

        try (Connection connexion = ConnexionBD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setString(1, "%" + motCle + "%");
            ps.setString(2, "%" + motCle + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    membres.add(convertirMembre(rs));
                }
            }
        }

        return membres;
    }


    // 4. Ajouter un membre
    public boolean ajouterMembre(Membre membre)
            throws SQLException {

        String sql = """
            INSERT INTO membre (
                nom, prenom, categorie, matricule,
                courriel, telephone, domaine, liste_rouge
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection connexion = ConnexionBD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setString(1, membre.getNom());
            ps.setString(2, membre.getPrenom());
            ps.setString(3, membre.getCategorie().name());

            // Matricule de l'étudiant
            if (membre instanceof Etudiant etudiant) {
                ps.setString(4, etudiant.getMatricule());
            } else {
                ps.setNull(4, java.sql.Types.VARCHAR);
            }

            ps.setString(5, membre.getCourriel());

            // Téléphone du professeur
            if (membre instanceof Professeur professeur) {
                ps.setString(6, professeur.getTelephone());
            } else {
                ps.setNull(6, java.sql.Types.VARCHAR);
            }

            ps.setString(7, membre.getDomaine());
            ps.setBoolean(8, membre.isListeRouge());

            return ps.executeUpdate() == 1;
        }
    }


    // 5. Modifier un membre
    public boolean modifierMembre(Membre membre)
            throws SQLException {

        String sql = """
            UPDATE membre
            SET nom = ?,
                prenom = ?,
                categorie = ?,
                matricule = ?,
                courriel = ?,
                telephone = ?,
                domaine = ?,
                liste_rouge = ?
            WHERE id_membre = ?
            """;

        try (Connection connexion = ConnexionBD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setString(1, membre.getNom());
            ps.setString(2, membre.getPrenom());
            ps.setString(3, membre.getCategorie().name());

            if (membre instanceof Etudiant etudiant) {
                ps.setString(4, etudiant.getMatricule());
            } else {
                ps.setNull(4, java.sql.Types.VARCHAR);
            }

            ps.setString(5, membre.getCourriel());

            if (membre instanceof Professeur professeur) {
                ps.setString(6, professeur.getTelephone());
            } else {
                ps.setNull(6, java.sql.Types.VARCHAR);
            }

            ps.setString(7, membre.getDomaine());
            ps.setBoolean(8, membre.isListeRouge());

            // Identifier le membre à modifier
            ps.setInt(9, membre.getId());

            return ps.executeUpdate() == 1;
        }
    }

    // 6. Mettre un membre sur la liste rouge
    public boolean mettreListeRouge(int id)
            throws SQLException {

        String sql = """
            UPDATE membre
            SET liste_rouge = TRUE
            WHERE id_membre = ?
            """;

        try (Connection connexion = ConnexionBD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() == 1;
        }
    }

    // Enlever un membre de la liste rouge
    public boolean enleverListeRouge(int id)
            throws SQLException {

        String sql = """
            UPDATE membre
            SET liste_rouge = FALSE
            WHERE id_membre = ?
            """;

        try (Connection connexion = ConnexionBD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() == 1;
        }
    }

    // 8. Supprimer un membre
    public boolean supprimerMembre(int id)
            throws SQLException {

        String sql = """
            DELETE FROM membre
            WHERE id_membre = ?
            """;

        try (Connection connexion = ConnexionBD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() == 1;
        }
    }

}
