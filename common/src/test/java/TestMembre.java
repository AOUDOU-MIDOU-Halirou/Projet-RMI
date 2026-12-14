
import ca.uqtr.annuaire.common.model.Etudiant;
import ca.uqtr.annuaire.common.model.Membre;
import ca.uqtr.annuaire.common.model.Professeur;

import java.util.List;

public class TestMembre {

    public static void main(String[] args) {

        Membre etudiant = new Etudiant(
                1, "Diallo", "Salma",
                "salma@example.com",
                "Informatique", false, "ET001"
        );

        Membre professeur = new Professeur(
                2, "Bernard", "Paul",
                "paul@example.com",
                "Cybersécurité", true, "819-555-0100"
        );

        List<Membre> membres = List.of(etudiant, professeur);

        for (Membre membre : membres) {

            System.out.println("-------------------------");
            System.out.println("Nom : " + membre.getNom());
            System.out.println("Prénom : " + membre.getPrenom());
            System.out.println("Catégorie : " + membre.getCategorie());
            System.out.println("Domaine : " + membre.getDomaine());
            System.out.println("Liste rouge : " + membre.isListeRouge());
        }
    }

}
