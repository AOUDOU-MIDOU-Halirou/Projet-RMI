package ca.uqtr.annuaire.client.controller;

import ca.uqtr.annuaire.client.view.AnnuaireView;
import ca.uqtr.annuaire.client.view.ConnexionAdminView;
import ca.uqtr.annuaire.client.view.MembreFormView;
import ca.uqtr.annuaire.common.dto.MembreDTO;
import ca.uqtr.annuaire.common.model.Categorie;

import ca.uqtr.annuaire.common.service.AnnuaireService;


import javax.swing.*;
import java.util.List;
import java.util.Scanner;

public class AnnuaireController {

    private final AnnuaireService service;
    private final AnnuaireView view;

    private List<MembreDTO> membres = List.of();

    private String token;

    public AnnuaireController(AnnuaireService service,
                              AnnuaireView view) {

        this.service = service;
        this.view = view;

        initialiserEvenements();
    }

    private void initialiserEvenements() {

        view.getBtnLister().addActionListener(
                e -> listerParCategorie());

        view.getBtnDomaine().addActionListener(
                e -> listerParDomaine());

        view.getBtnRechercher().addActionListener(
                e -> rechercherMembre());

        view.getBtnConnexion().addActionListener(
                e -> authentifier());

        view.getBtnDeconnexion().addActionListener(
                e -> deconnecter());

        view.getBtnAjouter().addActionListener(
                e -> ajouterMembre());

        view.getBtnModifier().addActionListener(
                e -> modifierMembre());

        view.getBtnSupprimer().addActionListener(
                e -> supprimerMembre());

        view.getBtnListeRouge().addActionListener(
                e -> mettreListeRouge());

        view.getBtnRetirer().addActionListener(
                e -> enleverListeRouge());
    }

    // SERVICES PUBLICS

    private void listerParCategorie() {

        try {

            Categorie categorie = (Categorie)
                    view.getCategorie().getSelectedItem();

            afficherMembres(
                    service.listerParCategorie(categorie));

        } catch (Exception e) {
            afficherErreur(e);
        }
    }

    private void listerParDomaine() {

        try {

            String domaine = view.getDomaine().getText().trim();

            if (domaine.isEmpty()) {
                afficherMessage("Veuillez saisir un domaine.");
                return;
            }

            afficherMembres(
                    service.listerProfesseursParDomaine(domaine));

        } catch (Exception e) {
            afficherErreur(e);
        }
    }

    private void rechercherMembre() {

        try {

            String motCle = view.getRecherche().getText().trim();

            if (motCle.isEmpty()) {
                afficherMessage("Veuillez saisir un mot-clé.");
                return;
            }

            afficherMembres(
                    service.rechercherMembre(motCle));

        } catch (Exception e) {
            afficherErreur(e);
        }
    }

    // AFFICHAGE DES MEMBRES

    private void afficherMembres(List<MembreDTO> resultat) {

        membres = resultat;

        view.getModele().setRowCount(0);

        for (MembreDTO membre : membres) {

            if (membre.isListeRouge()) {

                view.getModele().addRow(new Object[]{
                        null,
                        membre.getNom(),
                        membre.getPrenom(),
                        null,
                        null,
                        null,
                        null,
                        null,
                        "Liste rouge"
                });

            } else {

                view.getModele().addRow(new Object[]{
                        membre.getId(),
                        membre.getNom(),
                        membre.getPrenom(),
                        membre.getCategorie(),
                        membre.getMatricule(),
                        membre.getCourriel(),
                        membre.getTelephone(),
                        membre.getDomaine(),
                        "Public"
                });
            }
        }
    }

    private MembreDTO membreSelectionne() {

        int ligne = view.getTableau().getSelectedRow();

        if (ligne == -1) {

            afficherMessage("Veuillez sélectionner un membre.");

            return null;
        }

        int index = view.getTableau()
                .convertRowIndexToModel(ligne);

        return membres.get(index);
    }

    // AUTHENTIFICATION

    private void authentifier() {

        try {

            ConnexionAdminView connexion =
                    new ConnexionAdminView();

            if (!connexion.afficher(view)) {
                return;
            }

            token = service.authentifierAdmin(
                    connexion.getIdentifiant(),
                    connexion.getMotDePasse()
            );

            if (token != null) {

                view.activerAdministration(true);

                afficherMessage("Authentification réussie.");

            } else {

                afficherMessage("Identifiants incorrects.");
            }

        } catch (Exception e) {
            afficherErreur(e);
        }
    }

    private void deconnecter() {

        try {

            service.deconnecterAdmin(token);

            token = null;

            view.activerAdministration(false);

            afficherMessage("Déconnexion réussie.");

        } catch (Exception e) {
            afficherErreur(e);
        }
    }

    // SERVICES ADMINISTRATIFS

    private void ajouterMembre() {

        try {

            MembreFormView formulaire = new MembreFormView();

            if (formulaire.afficher(view, "Ajouter un membre")) {

                boolean resultat = service.ajouterMembre(
                        token, formulaire.getMembre(0));

                afficherResultat(resultat);
            }

        } catch (Exception e) {
            afficherErreur(e);
        }
    }

    private void modifierMembre() {

        try {

            MembreDTO membre = membreSelectionne();

            if (membre == null) {
                return;
            }

            if (membre.isListeRouge()) {

                afficherMessage(
                        "Les informations de ce membre sont masquées.");

                return;
            }

            MembreFormView formulaire = new MembreFormView();

            formulaire.remplirFormulaire(membre);

            if (formulaire.afficher(view, "Modifier un membre")) {

                boolean resultat = service.modifierMembre(
                        token,
                        formulaire.getMembre(membre.getId()));

                afficherResultat(resultat);
            }

        } catch (Exception e) {
            afficherErreur(e);
        }
    }

    private void supprimerMembre() {

        try {

            MembreDTO membre = membreSelectionne();

            if (membre == null) {
                return;
            }

            if (membre.getId() <= 0) {
                afficherMessage("Identifiant du membre indisponible.");
                return;
            }

            int confirmation = JOptionPane.showConfirmDialog(
                    view,
                    "Voulez-vous supprimer ce membre ?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmation == JOptionPane.YES_OPTION) {

                afficherResultat(
                        service.supprimerMembre(
                                token, membre.getId()));
            }

        } catch (Exception e) {
            afficherErreur(e);
        }
    }

    private void mettreListeRouge() {

        try {

            MembreDTO membre = membreSelectionne();

            if (membre == null) {
                return;
            }

            if (membre.isListeRouge()) {

                afficherMessage("Ce membre est déjà sur liste rouge.");

                return;
            }

            afficherResultat(
                    service.mettreListeRouge(
                            token, membre.getId()));

        } catch (Exception e) {
            afficherErreur(e);
        }
    }

    private void enleverListeRouge() {

        try {

            MembreDTO membre = membreSelectionne();

            if (membre == null) {
                return;
            }

            if (!membre.isListeRouge()) {

                afficherMessage("Ce membre n'est pas sur liste rouge.");

                return;
            }

            if (membre.getId() <= 0) {

                afficherMessage("Identifiant du membre indisponible.");

                return;
            }

            afficherResultat(
                    service.enleverListeRouge(
                            token, membre.getId()));

        } catch (Exception e) {
            afficherErreur(e);
        }
    }

    // MESSAGES

    private void afficherResultat(boolean resultat) {

        if (resultat) {

            afficherMessage("Opération réussie.");

            listerParCategorie();

        } else {

            afficherMessage("Opération échouée.");
        }
    }

    private void afficherMessage(String message) {

        JOptionPane.showMessageDialog(view, message);
    }

    private void afficherErreur(Exception e) {

        JOptionPane.showMessageDialog(
                view,
                e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
