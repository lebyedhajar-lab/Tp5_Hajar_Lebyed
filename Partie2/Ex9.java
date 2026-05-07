package Partie2;

class PaiementRefuseException extends Exception {
    public PaiementRefuseException(String message) {
        super(message);
    }
}

class CarteExpireeException extends Exception {
    public CarteExpireeException(String message) {
        super(message);
    }
}

class Paiement {
    private double plafond;
    private boolean carteExpiree;

    public Paiement(double plafond, boolean carteExpiree) {
        this.plafond = plafond;
        this.carteExpiree = carteExpiree;
    }

    public void payer(double montant) throws PaiementRefuseException, CarteExpireeException {
        if (carteExpiree) {
            throw new CarteExpireeException(
                "Erreur : votre carte est expirée !"
            );
        }
        if (montant > plafond) {
            throw new PaiementRefuseException(
                "Erreur : paiement refusé ! Montant " + montant + " DH dépasse le plafond de " + plafond + " DH"
            );
        }
        System.out.println("Paiement de " + montant + " DH effectué avec succès !");
    }
}

public class Ex9 {
    public static void main(String[] args) {
        Paiement p1 = new Paiement(1000, false);

        try {
            p1.payer(500);
        } catch (PaiementRefuseException | CarteExpireeException e) {
            System.out.println(e.getMessage());
        }

        try {
            p1.payer(1500);
        } catch (PaiementRefuseException | CarteExpireeException e) {
            System.out.println(e.getMessage());
        }

        Paiement p2 = new Paiement(1000, true);
        try {
            p2.payer(200);
        } catch (PaiementRefuseException | CarteExpireeException e) {
            System.out.println(e.getMessage());
        }
    }
}