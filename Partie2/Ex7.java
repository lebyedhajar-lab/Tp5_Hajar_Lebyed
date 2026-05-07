package Partie2;

public class Ex7 {

    static class QuotaDepasseException extends Exception {
        public QuotaDepasseException(double taille, double limite) {
            super("Quota dépassé : " + taille + "Mo > limite " + limite + "Mo");
        }
    }

    static void telechargerFichier(double taille) throws QuotaDepasseException {
        final double LIMITE = 100.0;
        if (taille > LIMITE) throw new QuotaDepasseException(taille, LIMITE);
        System.out.println("Téléchargement OK : " + taille + "Mo");
    }

    public static void main(String[] args) {
        double[] tests = {30,40,116};

        for (double taille : tests) {
            try {
                telechargerFichier(taille);
            } catch (QuotaDepasseException e) {
                System.out.println("[Erreur] " + e.getMessage());
            }
        }
    }
}