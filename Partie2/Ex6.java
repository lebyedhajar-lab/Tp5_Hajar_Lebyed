package Partie2;

public class Ex6 {

    static class StockInsuffisantException extends Exception {
        public StockInsuffisantException(int stock, int quantite) {
            super("Stock insuffisant (" + stock + ") pour retirer " + quantite);
        }
    }
    static class Produit {
        private String nom;
        private int stock;

        public Produit(String nom, int stock) {
            this.nom = nom;
            this.stock = stock;
        }
        public void retirerDuStock(int quantite) throws StockInsuffisantException {
            if (quantite > stock) throw new StockInsuffisantException(stock, quantite);
            stock -= quantite;
            System.out.println("Retrait OK.Stock restant de " + nom + " : " + stock);
        }
    }
    public static void main(String[] args) {
        Produit p = new Produit("lait", 18);

        int[] tests = {5,-3,19};

        for (int q : tests) {
            try {
                p.retirerDuStock(q);
            } catch (StockInsuffisantException e) {
                System.out.println("[Erreur] " + e.getMessage());
            }
        }
    }
}
