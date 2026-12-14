package ca.uqtr.annuaire.client.view;

import ca.uqtr.annuaire.common.dto.MembreDTO;
import ca.uqtr.annuaire.common.model.Categorie;
import ca.uqtr.annuaire.common.model.Etudiant;
import ca.uqtr.annuaire.common.model.Membre;
import ca.uqtr.annuaire.common.model.Professeur;

import javax.swing.*;
import java.awt.*;

public class MembreFormView {

    private final JTextField nom = new JTextField(20);
    private final JTextField prenom = new JTextField(20);
    private final JTextField courriel = new JTextField(20);
    private final JTextField domaine = new JTextField(20);
    private final JTextField matricule = new JTextField(20);
    private final JTextField telephone = new JTextField(20);

    private final JComboBox<Categorie> categorie =
            new JComboBox<>(Categorie.values());

    private final JCheckBox listeRouge =
            new JCheckBox("Mettre sur liste rouge");

    public MembreFormView() {

        categorie.addActionListener(e -> actualiserChamps());

        actualiserChamps();
    }

    private void actualiserChamps() {

        boolean etudiant =
                categorie.getSelectedItem() == Categorie.ETUDIANT;

        matricule.setEnabled(etudiant);
        telephone.setEnabled(!etudiant);
    }

    public boolean afficher(JFrame parent, String titre) {

        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));

        panel.add(new JLabel("Nom :"));
        panel.add(nom);

        panel.add(new JLabel("Prénom :"));
        panel.add(prenom);

        panel.add(new JLabel("Catégorie :"));
        panel.add(categorie);

        panel.add(new JLabel("Courriel :"));
        panel.add(courriel);

        panel.add(new JLabel("Domaine :"));
        panel.add(domaine);

        panel.add(new JLabel("Matricule :"));
        panel.add(matricule);

        panel.add(new JLabel("Téléphone :"));
        panel.add(telephone);

        panel.add(new JLabel("Confidentialité :"));
        panel.add(listeRouge);

        while (true) {

            int resultat = JOptionPane.showConfirmDialog(
                    parent,
                    panel,
                    titre,
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (resultat != JOptionPane.OK_OPTION) {
                return false;
            }

            if (validerChamps()) {
                return true;
            }

            JOptionPane.showMessageDialog(
                    parent,
                    "Veuillez remplir correctement les champs obligatoires.",
                    "Saisie invalide",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private boolean validerChamps() {

        if (nom.getText().isBlank()
                || prenom.getText().isBlank()
                || courriel.getText().isBlank()
                || domaine.getText().isBlank()) {

            return false;
        }

        if (!courriel.getText().trim()
                .matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            return false;
        }

        if (categorie.getSelectedItem() == Categorie.ETUDIANT) {
            return !matricule.getText().isBlank();
        }

        return !telephone.getText().isBlank();
    }

    public Membre getMembre(int id) {

        if (categorie.getSelectedItem() == Categorie.ETUDIANT) {

            return new Etudiant(
                    id,
                    nom.getText().trim(),
                    prenom.getText().trim(),
                    courriel.getText().trim(),
                    domaine.getText().trim(),
                    listeRouge.isSelected(),
                    matricule.getText().trim()
            );
        }

        return new Professeur(
                id,
                nom.getText().trim(),
                prenom.getText().trim(),
                courriel.getText().trim(),
                domaine.getText().trim(),
                listeRouge.isSelected(),
                telephone.getText().trim()
        );
    }

    public void remplirFormulaire(MembreDTO membre) {

        nom.setText(membre.getNom());
        prenom.setText(membre.getPrenom());
        courriel.setText(membre.getCourriel());
        domaine.setText(membre.getDomaine());

        categorie.setSelectedItem(membre.getCategorie());

        matricule.setText(membre.getMatricule());
        telephone.setText(membre.getTelephone());

        listeRouge.setSelected(membre.isListeRouge());

        actualiserChamps();
    }

}
