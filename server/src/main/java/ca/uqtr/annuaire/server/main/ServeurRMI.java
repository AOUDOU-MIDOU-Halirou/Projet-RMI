package ca.uqtr.annuaire.server.main;

import ca.uqtr.annuaire.server.service.AnnuaireServiceImpl;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServeurRMI {

    public static void main(String[] args) {

        try {

            System.setProperty("java.rmi.server.hostname", "172.18.1.12");

            Registry registry = LocateRegistry.createRegistry(1099);

            AnnuaireServiceImpl service = new AnnuaireServiceImpl();

            registry.rebind("AnnuaireService", service);

            System.out.println("Serveur RMI démarré.");
            System.out.println("Port : 1099");
            System.out.println("Service : AnnuaireService");
            System.out.println("En attente des clients...");

        } catch (Exception e) {

            System.err.println("Erreur du serveur RMI : "
                    + e.getMessage());

            e.printStackTrace();
        }
    }
}
