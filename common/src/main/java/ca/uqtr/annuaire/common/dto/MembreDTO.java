package ca.uqtr.annuaire.common.dto;
import ca.uqtr.annuaire.common.model.Categorie;
import java.io.Serializable;
import java.io.Serial;
public final class MembreDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // Attributs
    private final int id;
    private final String nom;
    private final String prenom;
    private final Categorie categorie;
    private final String matricule;
    private final String courriel;
    private final String telephone;
    private final String domaine;
    private final boolean listeRouge;

    // Constructeur
    public MembreDTO(int id, String nom, String prenom, Categorie categorie, String matricule, String courriel, String telephone, String domaine, boolean listeRouge) {

        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.categorie = categorie;
        this.matricule = matricule;
        this.courriel = courriel;
        this.telephone = telephone;
        this.domaine = domaine;
        this.listeRouge = listeRouge;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public String getMatricule() {
        return matricule;
    }

    public String getCourriel() {
        return courriel;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getDomaine() {
        return domaine;
    }

    public boolean isListeRouge() {
        return listeRouge;
    }

}
