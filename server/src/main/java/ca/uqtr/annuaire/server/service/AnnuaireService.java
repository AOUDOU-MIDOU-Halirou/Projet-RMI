package ca.uqtr.annuaire.server.service;

import ca.uqtr.annuaire.common.dto.MembreDTO;
import ca.uqtr.annuaire.common.model.Categorie;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface AnnuaireService extends Remote {

    List<MembreDTO> listerParCategorie(
            Categorie categorie
    ) throws RemoteException;

    List<MembreDTO> listerProfesseursParDomaine(
            String domaine
    ) throws RemoteException;

    List<MembreDTO> rechercherMembre(
            String motCle
    ) throws RemoteException;


    // AUTHENTIFICATION

    String authentifierAdmin(
            String identifiant,
            String motDePasse
    ) throws RemoteException;

    void deconnecterAdmin(
            String token
    ) throws RemoteException;

    // SERVICES ADMINISTRATIFS

    boolean ajouterMembre(
            String token,
            MembreDTO membre
    ) throws RemoteException;

    boolean supprimerMembre(
            String token,
            int idMembre
    ) throws RemoteException;

    boolean modifierMembre(
            String token,
            MembreDTO membre
    ) throws RemoteException;

    boolean mettreListeRouge(
            String token,
            int idMembre
    ) throws RemoteException;

    boolean enleverListeRouge(
            String token,
            int idMembre
    ) throws RemoteException;
}
