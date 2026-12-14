package ca.uqtr.annuaire.common.model;
import java.io.Serializable;
import java.io.Serial;
public abstract class Membre implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // Attributs
    private int id;
    private String nom;
    private String prenom;
    private String courriel;
    private String domaine;
    private boolean listeRouge;

    // Constructeur
    protected Membre(int id, String nom, String prenom, String courriel, String domaine, boolean listeRouge) {

        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.courriel = courriel;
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

    public String getCourriel() {
        return courriel;
    }

    public String getDomaine() {
        return domaine;
    }

    public boolean isListeRouge() {
        return listeRouge;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setCourriel(String courriel) {
        this.courriel = courriel;
    }

    public void setDomaine(String domaine) {
        this.domaine = domaine;
    }

    public void setListeRouge(boolean listeRouge) {
        this.listeRouge = listeRouge;
    }

    // Méthode abstraite
    public abstract Categorie getCategorie();
}
