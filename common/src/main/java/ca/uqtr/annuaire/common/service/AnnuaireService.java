package ca.uqtr.annuaire.common.service;
import ca.uqtr.annuaire.common.dto.MembreDTO;
import ca.uqtr.annuaire.common.model.Categorie;
import ca.uqtr.annuaire.common.model.Membre;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface AnnuaireService extends Remote {

    // les services publics, accessible aux utilisateurs
    // 1. Lister les membres par catégorie
    List<MembreDTO> listerParCategorie(Categorie categorie)
            throws RemoteException;

    // 2. Lister les professeurs par domaine
    List<MembreDTO> listerProfesseursParDomaine(String domaine)
            throws RemoteException;

    // 3. Rechercher un membre
    List<MembreDTO> rechercherMembre(String motCle)
            throws RemoteException;


    // le service d'authentification de l'administrateur

    String authentifierAdmin(String identifiant,
                             String motDePasse)
            throws RemoteException;

    void deconnecterAdmin(String token)
            throws RemoteException;

    // Les services auquels l'administrateur a acces

    // 4. Ajouter un membre
    boolean ajouterMembre(String token, Membre membre)
            throws RemoteException;

    // 5. Supprimer un membre
    boolean supprimerMembre(String token, int id)
            throws RemoteException;

    // 6. Modifier un membre
    boolean modifierMembre(String token, Membre membre)
            throws RemoteException;

    // 7. Mettre un membre sur la liste rouge
    boolean mettreListeRouge(String token, int id)
            throws RemoteException;

    // 8. Enlever un membre de la liste rouge
    boolean enleverListeRouge(String token, int id)
            throws RemoteException;


}
