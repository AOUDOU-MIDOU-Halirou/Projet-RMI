package ca.uqtr.annuaire.server.database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class ConnexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/annuaire";

    private static final String USER = "annuaire_app";

    private ConnexionBD() {
    }

    public static Connection getConnection()
            throws SQLException {

        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new SQLException(
                    "La variable DB_PASSWORD est absente."
            );
        }

        return DriverManager.getConnection(
                URL, USER, password
        );
    }





}
