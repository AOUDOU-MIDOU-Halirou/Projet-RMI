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

    // Utilisation :
    //   java -jar client.jar                (serveur sur la même machine)
    //   java -jar client.jar 192.168.1.20   (IP de la machine du serveur)
    public static void main(String[] args) {

        String hote = (args.length > 0 && !args[0].isBlank())
                ? args[0].trim()
                : "localhost";

        try {

            AnnuaireService service = ConnexionRMI.connecter(hote);

            SwingUtilities.invokeLater(() -> {

                AnnuaireView view = new AnnuaireView();

                new AnnuaireController(service, view);

                view.setVisible(true);
            });

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Impossible de se connecter au serveur RMI (" + hote + ":1099).\n"
                            + "Vérifiez que le serveur est démarré et que l'adresse est correcte.",
                    "Erreur de connexion",
                    JOptionPane.ERROR_MESSAGE
            );

            System.exit(1);
        }
    }
}
