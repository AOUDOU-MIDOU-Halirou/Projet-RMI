package ca.uqtr.annuaire.client.main;

import ca.uqtr.annuaire.client.controller.AnnuaireController;
import ca.uqtr.annuaire.client.network.ConnexionRMI;
import ca.uqtr.annuaire.client.view.AnnuaireView;
import ca.uqtr.annuaire.common.dto.MembreDTO;
import ca.uqtr.annuaire.common.model.Categorie;
import ca.uqtr.annuaire.common.service.AnnuaireService;

import javax.swing.*;
import java.util.List;

public class Client {
    public static void main(String[] args) {

        try {

            AnnuaireService service = ConnexionRMI.connecter();

            SwingUtilities.invokeLater(() -> {

                AnnuaireView view = new AnnuaireView();

                new AnnuaireController(service, view);

                view.setVisible(true);
            });

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Impossible de se connecter au serveur RMI.",
                    "Erreur de connexion",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
