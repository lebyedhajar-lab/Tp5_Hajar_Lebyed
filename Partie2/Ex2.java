package Partie2;

class MontantInvalideException extends Exception {
    public MontantInvalideException(String message) {
        super(message);
    }
}
class CompteBancaire2 {
    private String code;
    private double solde;

    public CompteBancaire2(String code, double solde) {
        this.code = code;
        this.solde = solde;
    }

    public void retirer(double montant) throws MontantInvalideException, SoldeInsuffisantException {
        if (montant <= 0) {
            throw new MontantInvalideException(
                "Erreur : montant invalide (" + montant + " DH) !(Le montant doit être supérieur à 0)"
            );
        }
        if (montant > solde) {
            throw new SoldeInsuffisantException(
                "Erreur : solde insuffisant ! Solde actuel : " + solde + " DH"
            );
        }
        solde -= montant;
        System.out.println("Retrait de " + montant + " DH effectué. Nouveau solde : " + solde + " DH");
    }

    public void verser(double montant) throws MontantInvalideException {
        if (montant <= 0) {
            throw new MontantInvalideException(
                "Erreur : montant invalide (" + montant + " DH)! (Le montant doit être supérieur à 0)"
            );
        }
        solde += montant;
        System.out.println("Versement de " + montant + " DH effectué.");
    }

    public double getSolde() {
        return solde;
    }
}
public class Ex2 {
    public static void main(String[] args) {

        CompteBancaire2 compte = new CompteBancaire2("C12345", 4000);

        System.out.println("Compte : C12345 ");
        System.out.println("Solde initial : " + compte.getSolde() + " DH\n");

        try {
            compte.verser(400);
        } catch (MontantInvalideException e) {
            System.out.println(e.getMessage());
        }

        try {
            compte.verser(-300);
        } catch (MontantInvalideException e) {
            System.out.println(e.getMessage());
        }

        try {
            compte.retirer(0);
        } catch (MontantInvalideException | SoldeInsuffisantException e) {
            System.out.println(e.getMessage());
        }
        try {
            compte.retirer(600);
        } catch (MontantInvalideException | SoldeInsuffisantException e) {
            System.out.println(e.getMessage());
        }
    }
}