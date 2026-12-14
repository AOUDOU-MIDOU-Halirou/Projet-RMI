import ca.uqtr.annuaire.common.dto.MembreDTO;
import ca.uqtr.annuaire.common.model.Categorie;

public class TestMembreDTO {

    public static void main(String[] args) {

        MembreDTO membre = new MembreDTO(
                1,
                "Diallo",
                "Salma",
                Categorie.ETUDIANT,
                "ET001",
                "salma@example.com",
                null,
                "Informatique",
                false
        );

        System.out.println("ID : " + membre.getId());
        System.out.println("Nom : " + membre.getNom());
        System.out.println("Prénom : " + membre.getPrenom());
        System.out.println("Catégorie : " + membre.getCategorie());
        System.out.println("Matricule : " + membre.getMatricule());
        System.out.println("Courriel : " + membre.getCourriel());
        System.out.println("Téléphone : " + membre.getTelephone());
        System.out.println("Domaine : " + membre.getDomaine());
        System.out.println("Liste rouge : " + membre.isListeRouge());
    }
}
