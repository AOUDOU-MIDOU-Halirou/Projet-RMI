package ca.uqtr.annuaire.client.network;

import ca.uqtr.annuaire.common.service.AnnuaireService;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConnexionRMI {

    public static AnnuaireService connecter()
            throws RemoteException, NotBoundException {

        Registry registry = LocateRegistry.getRegistry("172.18.1.12", 1099);

        return (AnnuaireService)
                registry.lookup("AnnuaireService");
    }
}
