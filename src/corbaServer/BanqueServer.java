package corbaServer;

import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*;

import corbaBanque.*;
import service.BanqueImpl;

public class BanqueServer {

    public static void main(String[] args) {
        try {
            // 🟢 a. Initialiser l’ORB
            ORB orb = ORB.init(args, null);

            // 🟢 b. Initialiser le POA et activer son gestionnaire
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();

            // 🟢 c. Configurer l’annuaire (Naming Service)
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // 🟢 d. Créer le servant (BanqueImpl)
            BanqueImpl banqueImpl = new BanqueImpl();

            // 🟢 e. Enregistrer la référence de l’objet dans l’ORB
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(banqueImpl);
            IBanqueRemote href = IBanqueRemoteHelper.narrow(ref);

            // Nom sous lequel l’objet sera enregistré dans le Naming Service
            String name = "Banque";
            NameComponent path[] = ncRef.to_name(name);
            ncRef.rebind(path, href);

            System.out.println("Serveur Banque prêt et en attente des requêtes clients");

            // 🟢 f. Mettre l’ORB en attente
            orb.run();

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Serveur Banque arrêté.");
    }
}
