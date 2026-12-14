package ca.uqtr.annuaire.server.security;

import ca.uqtr.annuaire.server.dao.AdministrateurDAO;

import java.sql.SQLException;

public class AuthentificationService {

    private final AdministrateurDAO administrateurDAO;

    public AuthentificationService() {
        this.administrateurDAO = new AdministrateurDAO();
    }

    public boolean authentifier(
            String identifiant,
            String motDePasse) throws SQLException {

        // Vérification des paramètres
        if (identifiant == null || identifiant.isBlank()
                || motDePasse == null || motDePasse.isBlank()) {
            return false;
        }

        // Récupération du hash dans la base de données
        String hash = administrateurDAO
                .rechercherMotDePasseHash(identifiant);

        // Vérification de l'existence du compte
        if (hash == null) {
            return false;
        }

        // Vérification du mot de passe
        return PassWordUtils.verifierMotDePasse(
                motDePasse, hash
        );
    }
}
