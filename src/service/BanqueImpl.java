package service;
import corbaBanque.*;
import java.util.ArrayList;
import java.util.List;
public class BanqueImpl extends IBanqueRemotePOA {
    private List<Compte> comptes = new ArrayList<>();
    private int nextCode = 1;
    public BanqueImpl() {
        comptes.add(new Compte(1, 1000));
        comptes.add(new Compte(2, 2500));
        comptes.add(new Compte(3, 800));
        nextCode = 4;
    }
    // 🟢 1. creerCompte prend un Compte comme paramètre
    @Override
    public void creerCompte(Compte c) {
        c.code = nextCode++;
        comptes.add(c);
        System.out.println("Compte créé : code=" + c.code + " | solde=" + c.solde);
    }
    // 🟢 2. verser(float, int)
    @Override
    public void verser(float montant, int code) {
        Compte c = getCompte(code);
        if (c != null) {
            c.solde += montant;
            System.out.println("Versement de " + montant + " sur le compte " + code);
        } else {
            System.out.println("Compte introuvable !");
        }
    }
    // 🟢 3. retirer(float, int)
    @Override
    public void retirer(float montant, int code) {
        Compte c = getCompte(code);
        if (c != null) {
            if (c.solde >= montant) {
                c.solde -= montant;
                System.out.println("Retrait de " + montant + " du compte " + code);
            } else {
                System.out.println("Solde insuffisant !");
            }
        } else {
            System.out.println("Compte introuvable !");
        }
    }
    @Override
    public Compte getCompte(int code) {
        for (Compte c : comptes) {
            if (c.code == code)
                return c;
        }
        System.out.println("getCompte : compte introuvable ! code=" + code);
        // Ne jamais retourner null à CORBA
        return new Compte(-1, 0); // code=-1 signifie "compte inexistant"
    }
    @Override
    public Compte[] getComptes() {
        return comptes.toArray(new Compte[0]);
    }
    // 🟢 4. conversion renvoie peut-être un double
    @Override
    public double conversion(float montant) {
        return montant / 3.3; // Dinar → Euro
    }
}
