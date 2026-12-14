package ca.uqtr.annuaire.common.model;
import java.io.Serial;
public class Etudiant extends Membre {

    @Serial
    private static final long serialVersionUID = 1L;

    // Attribut spécifique
    private String matricule;

    // Constructeur
    public Etudiant(int id, String nom, String prenom, String courriel, String domaine, boolean listeRouge, String matricule) {

        super(id, nom, prenom, courriel, domaine, listeRouge);

        this.matricule = matricule;
    }

    // Getter
    public String getMatricule() {
        return matricule;
    }

    // Setter
    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    @Override
    public Categorie getCategorie() {
        return Categorie.ETUDIANT;
    }
}
