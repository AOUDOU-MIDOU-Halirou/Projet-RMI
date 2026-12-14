import ca.uqtr.annuaire.common.dto.MembreDTO;
import ca.uqtr.annuaire.common.model.Categorie;
import ca.uqtr.annuaire.common.model.Etudiant;
import ca.uqtr.annuaire.server.dao.MembreDAO;

import java.sql.SQLException;
import java.util.List;
public class TestMembreDAO {

    public static void main(String[] args) throws SQLException {

        MembreDAO dao = new MembreDAO();

        try {

            List<MembreDTO> etudiants =
                    dao.listerParCategorie(Categorie.ETUDIANT);

            System.out.println("===== ETUDIANTS =====");

            for (MembreDTO membre : etudiants) {
                System.out.println(
                        membre.getNom() + " " +
                                membre.getPrenom()
                );
            }

            System.out.println("Nombre : " + etudiants.size());


            List<MembreDTO> professeurs =
                    dao.listerParCategorie(Categorie.PROFESSEUR);

            System.out.println("\n===== PROFESSEURS =====");

            for (MembreDTO membre : professeurs) {
                System.out.println(
                        membre.getNom() + " " +
                                membre.getPrenom()
                );
            }

            System.out.println("Nombre : " + professeurs.size());

        } catch (SQLException e) {
            System.err.println("Erreur SQL : " + e.getMessage());
        }

        System.out.println("\n===== PROFESSEURS PAR DOMAINE =====");

        List<MembreDTO> professeursDomaine =
                dao.listerProfesseursParDomaine("Informatique");

        for (MembreDTO membre : professeursDomaine) {
            System.out.println(
                    membre.getNom() + " " +
                            membre.getPrenom() + " - " +
                            membre.getDomaine()
            );
        }

        System.out.println("Nombre : " + professeursDomaine.size());


// Test 3 : Recherche d'un membre
        System.out.println("\n===== RECHERCHE D'UN MEMBRE =====");

        List<MembreDTO> recherche =
                dao.rechercherMembre("Salma");

        for (MembreDTO membre : recherche) {
            System.out.println(
                    membre.getNom() + " " +
                            membre.getPrenom()
            );
        }

        System.out.println("Nombre : " + recherche.size());

/*
// Test 4 : Ajouter un étudiant
        System.out.println("\n===== AJOUT D'UN MEMBRE =====");

        Etudiant nouvelEtudiant = new Etudiant(
                0,
                "Camara",
                "Amadou",
                "amadou.camara@example.com",
                "Informatique",
                false,
                "E0010"
        );

        boolean ajout = dao.ajouterMembre(nouvelEtudiant);

        System.out.println("Ajout réussi : " + ajout);

        List<MembreDTO> verification =
                dao.rechercherMembre("Camara");

        for (MembreDTO membre : verification) {
            System.out.println(
                    membre.getId() + " - " +
                            membre.getNom() + " " +
                            membre.getPrenom()
            );
        }
*/
// Test 5 : Modifier un membre
        System.out.println("\n===== MODIFICATION D'UN MEMBRE =====");

        Etudiant etudiantModifie = new Etudiant(
                11,
                "Camara",
                "Amadou",
                "camara.amadou@example.com",
                "Cybersécurité",
                false,
                "EOO10"

        );

        boolean modification = dao.modifierMembre(etudiantModifie);

        System.out.println("Modification réussie : " + modification);

// Vérification de la modification
        List<MembreDTO> verificationModification =
                dao.rechercherMembre("Camara");

        for (MembreDTO membre : verificationModification) {

            System.out.println("ID : " + membre.getId());
            System.out.println("Nom : " + membre.getNom());
            System.out.println("Prénom : " + membre.getPrenom());
            System.out.println("Matricule : " + membre.getMatricule());
            System.out.println("Courriel : " + membre.getCourriel());
            System.out.println("Domaine : " + membre.getDomaine());
        }

        // Test 6 : Mettre un membre sur la liste rouge
        System.out.println("\n===== MISE SUR LISTE ROUGE =====");

        boolean miseListeRouge = dao.mettreListeRouge(11);

        System.out.println("Opération réussie : " + miseListeRouge);

        // Test 7 : Enlever un membre de la liste rouge
        System.out.println("\n===== RETRAIT DE LA LISTE ROUGE =====");

        boolean retraitListeRouge = dao.enleverListeRouge(11);

        System.out.println("Opération réussie : " + retraitListeRouge);

        // Test 8 : Supprimer un membre
        System.out.println("\n===== SUPPRESSION D'UN MEMBRE =====");

        boolean suppression = dao.supprimerMembre(12);

        System.out.println("Suppression réussie : " + suppression);

        // Vérification après suppression
        List<MembreDTO> verificationSuppression =
                dao.rechercherMembre("Camara");

        for (MembreDTO membre : verificationSuppression) {

            System.out.println("ID : " + membre.getId());
            System.out.println("Nom : " + membre.getNom());
            System.out.println("Prénom : " + membre.getPrenom());
        }

        System.out.println(
                "Nombre : " + verificationSuppression.size()
        );

    }


}
