package ca.uqtr.annuaire.server.service;
import ca.uqtr.annuaire.common.dto.MembreDTO;
import ca.uqtr.annuaire.common.model.Categorie;
import ca.uqtr.annuaire.common.model.Membre;
import ca.uqtr.annuaire.common.service.AnnuaireService;
import ca.uqtr.annuaire.server.dao.MembreDAO;
import ca.uqtr.annuaire.server.security.AuthentificationService;
import ca.uqtr.annuaire.server.security.AutorisationService;
import ca.uqtr.annuaire.server.security.SessionManager;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AnnuaireServiceImpl extends UnicastRemoteObject implements AnnuaireService {

    private final MembreDAO membreDAO;

    private final AuthentificationService authentificationService;

    private final SessionManager sessionManager;

    private final AutorisationService autorisationService;

    public AnnuaireServiceImpl() throws RemoteException {

        this(0);
    }

    // port : port des appels RMI. Avec 1099 (celui du registre),
    // un seul port est à ouvrir dans le pare-feu.
    public AnnuaireServiceImpl(int port) throws RemoteException {

        super(port);

        this.membreDAO = new MembreDAO();

        this.authentificationService =
                new AuthentificationService();

        this.sessionManager = new SessionManager();

        this.autorisationService =
                new AutorisationService(sessionManager);
    }

    @Override
    public List<MembreDTO> listerParCategorie(Categorie categorie) throws RemoteException {
        try {

            // Liste rouge : seuls le nom et le prénom quittent le serveur
            return protegerConfidentialite(membreDAO.listerParCategorie(categorie));

        } catch (SQLException e) {

            throw new RemoteException(
                    "Erreur lors de la consultation par catégorie."
            );
        }
    }

    @Override
    public List<MembreDTO> listerProfesseursParDomaine(String domaine) throws RemoteException {
        try {

            return protegerConfidentialite(membreDAO.listerProfesseursParDomaine(domaine));

        } catch (SQLException e) {

            throw new RemoteException(
                    "Erreur lors de la consultation par domaine."
            );
        }
    }

    @Override
    public List<MembreDTO> rechercherMembre(String motCle) throws RemoteException {
        try {

            return protegerConfidentialite(membreDAO.rechercherMembre(motCle));

        } catch (SQLException e) {

            throw new RemoteException(
                    "Erreur lors de la recherche du membre."
            );
        }
    }

    @Override
    public String authentifierAdmin(String identifiant, String motDePasse) throws RemoteException {

        try {

            if (authentificationService.authentifier(identifiant, motDePasse)) {

                return sessionManager.creerSession();
            }

            return null;

        } catch (SQLException e) {

            throw new RemoteException(
                    "Erreur interne lors de l'authentification."
            );
        }
    }

    @Override
    public void deconnecterAdmin(String token) throws RemoteException {

        sessionManager.fermerSession(token);
    }

    @Override
    public boolean ajouterMembre(String token, Membre membre) throws RemoteException {

        autorisationService.verifierAutorisation(token);

        try {
            return membreDAO.ajouterMembre(membre);

        } catch (SQLException e) {
            throw new RemoteException("Erreur lors de l'ajout.");
        }

    }

    @Override
    public boolean supprimerMembre(String token, int id) throws RemoteException {
        autorisationService.verifierAutorisation(token);

        try {
            return membreDAO.supprimerMembre(id);

        } catch (SQLException e) {
            throw new RemoteException("Erreur lors de la suppression.");
        }
    }

    @Override
    public boolean modifierMembre(String token, Membre membre) throws RemoteException {
        autorisationService.verifierAutorisation(token);

        try {
            return membreDAO.modifierMembre(membre);

        } catch (SQLException e) {
            throw new RemoteException("Erreur lors de la modification.");
        }
    }

    @Override
    public boolean mettreListeRouge(String token, int id) throws RemoteException {
        autorisationService.verifierAutorisation(token);

        try {
            return membreDAO.mettreListeRouge(id);

        } catch (SQLException e) {
            throw new RemoteException("Erreur de mise sur liste rouge.");
        }
    }

    @Override
    public boolean enleverListeRouge(String token, int id) throws RemoteException {
        autorisationService.verifierAutorisation(token);

        try {
            return membreDAO.enleverListeRouge(id);

        } catch (SQLException e) {
            throw new RemoteException("Erreur de retrait de la liste rouge.");
        }
    }

    private List<MembreDTO> protegerConfidentialite(List<MembreDTO> membres) {

        List<MembreDTO> resultat = new ArrayList<>();

        for (MembreDTO membre : membres) {

            if (membre.isListeRouge()) {

                // On garde l'identifiant (pas une donnée personnelle) :
                // l'administrateur en a besoin pour retirer le membre
                // de la liste rouge ou le supprimer
                resultat.add(new MembreDTO(
                        membre.getId(),
                        membre.getNom(),
                        membre.getPrenom(),
                        null,
                        null,
                        null,
                        null,
                        null,
                        true
                ));

            } else {

                resultat.add(membre);
            }
        }

        return resultat;
    }

}
