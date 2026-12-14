package ca.uqtr.annuaire.server.database;

import java.sql.Connection;
import java.sql.SQLException;

public class TestConnexionBD {
    
    public static void main(String[] args) {

        try (Connection connexion =
                     ConnexionBD.getConnection()) {

            if (connexion.isValid(5)) {
                System.out.println(
                        "Connexion à MySQL réussie !"
                );
            } else {
                System.out.println(
                        "Connexion non valide."
                );
            }

        } catch (SQLException e) {
            System.err.println(
                    "Erreur de connexion : "
                            + e.getMessage()
            );
        }
    }
}
