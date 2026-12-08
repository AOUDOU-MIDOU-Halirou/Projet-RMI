package ca.uqtr.annuaire.client.view;

import javax.swing.*;
import java.awt.*;

public class ConnexionAdeminView {

    private final JTextField identifiant = new JTextField(15);
    private final JPasswordField motDePasse = new JPasswordField(15);

    public boolean afficher(JFrame parent) {

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));

        panel.add(new JLabel("Identifiant :"));
        panel.add(identifiant);

        panel.add(new JLabel("Mot de passe :"));
        panel.add(motDePasse);

        int resultat = JOptionPane.showConfirmDialog(
                parent,
                panel,
                "Connexion administrateur",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        return resultat == JOptionPane.OK_OPTION;
    }

    public String getIdentifiant() {
        return identifiant.getText().trim();
    }

    public String getMotDePasse() {
        return new String(motDePasse.getPassword());
    }
}
