package ca.uqtr.annuaire.common.model;
import java.io.Serial;
public class Professeur extends Membre {

    @Serial
    private static final long serialVersionUID = 1L;

    // Attribut spécifique
    private String telephone;

    // Constructeur
    public Professeur(int id, String nom, String prenom, String courriel, String domaine, boolean listeRouge, String telephone) {

        super(id, nom, prenom, courriel, domaine, listeRouge);

        this.telephone = telephone;
    }

    // Getter
    public String getTelephone() {
        return telephone;
    }

    // Setter
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    @Override
    public Categorie getCategorie() {
        return Categorie.PROFESSEUR;
    }
}
