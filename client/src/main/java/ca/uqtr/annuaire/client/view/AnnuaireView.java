package ca.uqtr.annuaire.client.view;

import ca.uqtr.annuaire.common.model.Categorie;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AnnuaireView extends JFrame {

    private final JComboBox<Categorie> categorie =
            new JComboBox<>(Categorie.values());

    private final JTextField domaine = new JTextField(15);
    private final JTextField recherche = new JTextField(15);

    private final JButton btnLister = new JButton("Lister");
    private final JButton btnDomaine = new JButton("Par domaine");
    private final JButton btnRechercher = new JButton("Rechercher");

    private final JButton btnConnexion = new JButton("Connexion");
    private final JButton btnDeconnexion = new JButton("Déconnexion");
    private final JButton btnAjouter = new JButton("Ajouter");
    private final JButton btnModifier = new JButton("Modifier");
    private final JButton btnSupprimer = new JButton("Supprimer");
    private final JButton btnListeRouge = new JButton("Liste rouge");
    private final JButton btnRetirer = new JButton("Retirer liste rouge");

    private final JLabel statut = new JLabel("Mode visiteur");

    private final DefaultTableModel modele = new DefaultTableModel(
            new String[]{
                    "ID", "Nom", "Prénom", "Catégorie",
                    "Matricule", "Courriel", "Téléphone",
                    "Domaine", "Statut"
            }, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tableau = new JTable(modele);

    public AnnuaireView() {

        setTitle("Annuaire universitaire");
        setSize(1200, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // En-tête
        JLabel titre = new JLabel("Annuaire universitaire", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 28));
        titre.setForeground(Color.WHITE);

        JPanel entete = new JPanel(new BorderLayout());
        entete.setBackground(new Color(24, 54, 83));
        entete.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        entete.add(titre, BorderLayout.CENTER);

        // Consultation
        JPanel consultation = new JPanel(new FlowLayout());

        consultation.setBorder(
                BorderFactory.createTitledBorder("Consultation de l'annuaire")
        );

        consultation.add(new JLabel("Catégorie :"));
        consultation.add(categorie);
        consultation.add(btnLister);

        consultation.add(new JLabel("Domaine :"));
        consultation.add(domaine);
        consultation.add(btnDomaine);

        consultation.add(new JLabel("Recherche :"));
        consultation.add(recherche);
        consultation.add(btnRechercher);

        JPanel haut = new JPanel(new BorderLayout());
        haut.add(entete, BorderLayout.NORTH);
        haut.add(consultation, BorderLayout.SOUTH);

        add(haut, BorderLayout.NORTH);

        // Tableau des membres
        tableau.setRowHeight(28);
        tableau.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tableau.setAutoCreateRowSorter(true);
        tableau.getTableHeader().setReorderingAllowed(false);

        add(new JScrollPane(tableau), BorderLayout.CENTER);

        // Administration
        JPanel administration = new JPanel(new FlowLayout());

        administration.setBorder(
                BorderFactory.createTitledBorder("Administration")
        );

        administration.add(btnConnexion);
        administration.add(btnAjouter);
        administration.add(btnModifier);
        administration.add(btnSupprimer);
        administration.add(btnListeRouge);
        administration.add(btnRetirer);
        administration.add(btnDeconnexion);

        JPanel bas = new JPanel(new BorderLayout());
        bas.add(administration, BorderLayout.CENTER);
        bas.add(statut, BorderLayout.SOUTH);

        add(bas, BorderLayout.SOUTH);

        activerAdministration(false);
    }

    public void activerAdministration(boolean actif) {

        btnAjouter.setEnabled(actif);
        btnModifier.setEnabled(actif);
        btnSupprimer.setEnabled(actif);
        btnListeRouge.setEnabled(actif);
        btnRetirer.setEnabled(actif);
        btnDeconnexion.setEnabled(actif);
        btnConnexion.setEnabled(!actif);

        statut.setText(actif
                ? "Mode administrateur"
                : "Mode visiteur");
    }

    // Getters

    public JComboBox<Categorie> getCategorie() {
        return categorie;
    }

    public JTextField getDomaine() {
        return domaine;
    }

    public JTextField getRecherche() {
        return recherche;
    }

    public JTable getTableau() {
        return tableau;
    }

    public DefaultTableModel getModele() {
        return modele;
    }

    public JButton getBtnLister() {
        return btnLister;
    }

    public JButton getBtnDomaine() {
        return btnDomaine;
    }

    public JButton getBtnRechercher() {
        return btnRechercher;
    }

    public JButton getBtnConnexion() {
        return btnConnexion;
    }

    public JButton getBtnDeconnexion() {
        return btnDeconnexion;
    }

    public JButton getBtnAjouter() {
        return btnAjouter;
    }

    public JButton getBtnModifier() {
        return btnModifier;
    }

    public JButton getBtnSupprimer() {
        return btnSupprimer;
    }

    public JButton getBtnListeRouge() {
        return btnListeRouge;
    }

    public JButton getBtnRetirer() {
        return btnRetirer;
    }
}
