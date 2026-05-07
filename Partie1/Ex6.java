package Partie1;
public class Ex6 {
    enum Etat {ON,OFF}
    static class Machine {
        private Etat etat;

        public Machine() {
            this.etat = Etat.OFF;
        }
        public void demarrer() {
            if (etat == Etat.ON) {
                throw new IllegalStateException(
                    "Erreur : la machine est déjà en marche!");
            }
            etat = Etat.ON;
            System.out.println("Machine démarrée avec succès [état : ON]");
        }
        public void arreter() {
            etat = Etat.OFF;
            System.out.println("Machine arrêtée [état : OFF]");
        }
        public Etat getEtat() {return etat;}
    }
    public static void main(String[] args) {
        Machine machine = new Machine();
        try {
            machine.demarrer(); 
            machine.demarrer();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        machine.arreter(); 
        try {
            machine.demarrer();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}