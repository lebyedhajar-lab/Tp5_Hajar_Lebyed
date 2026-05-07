package Partie2;

class SoldeInsuffisantException extends Exception {
    public SoldeInsuffisantException(String message) {
        super(message);
    }
}
class CompteBancaire {
    private String code;
    private double solde;

    public CompteBancaire(String code, double solde) {
        this.code = code;
        this.solde = solde;
    }
    public void retirer(double montant) throws SoldeInsuffisantException {
        if (montant > solde) {
            throw new SoldeInsuffisantException(
                "Erreur : solde insuffisant ! Solde actuel : " + solde);}
        solde -= montant;
        System.out.println("Retrait de " + montant + " DH effectué.");
    }

    public void verser(double montant) {
        solde += montant;
        System.out.println("Versement de " + montant + " DH effectué.");
    }

    public double getSolde() { return solde;}
    public String getCode() {return code;}
	}

public class Ex1 {
    public static void main(String[] args) {

        CompteBancaire compte = new CompteBancaire("C12345",4000);

        System.out.println("Compte : " + compte.getCode() );
        System.out.println("Solde initial : " + compte.getSolde() + " DH\n");

        compte.verser(1000);

        try {
            compte.retirer(300);
        } catch (SoldeInsuffisantException e) {
            System.out.println(e.getMessage());
        }

        try {
            compte.retirer(5000);
        } catch (SoldeInsuffisantException e) {
            System.out.println(e.getMessage());
        }
    }
}