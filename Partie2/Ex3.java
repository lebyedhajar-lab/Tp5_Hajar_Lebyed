package Partie2;

public class Ex3 {

    static class MontantInvalideException extends Exception {
        public MontantInvalideException(double montant) {
            super("Montant invalide : " + montant);
        }
    }
    static class SoldeInsuffisantException extends Exception {
        public SoldeInsuffisantException(double solde, double montant) {
            super("Solde insuffisant ");
        }
    }
    static class CompteBancaire {
        private String code;
        private double solde;

        public CompteBancaire(String code, double solde) {
            this.code = code;
            this.solde = solde;
        }
        public void retirer(double montant) throws MontantInvalideException, SoldeInsuffisantException {
            if (montant <= 0) throw new MontantInvalideException(montant);
            if (montant > solde) throw new SoldeInsuffisantException(solde, montant);
            solde -= montant;
            System.out.println("Retrait OK. (Solde : " + solde+")");
        }
    }

    public static void main(String[] args) {
        CompteBancaire c = new CompteBancaire("C12345",2000);

        double[] tests = {200,-300,3000};

        for (double montant : tests) {
            try {
                c.retirer(montant);
            } catch (MontantInvalideException | SoldeInsuffisantException e) {
                System.out.println("[Erreur] " + e.getMessage());
            }
        }
    }
}