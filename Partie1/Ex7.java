package Partie1;

public class Ex7 {
    public static void C() throws Exception {
        System.out.println("Méthode C exécutée");
        throw new Exception("Erreur lancée depuis la méthode C !");
    }

    public static void B() throws Exception {
        System.out.println("Méthode B exécutée");
        C();
    }
    public static void A() {
        System.out.println("Méthode A exécutée");
        try {
            B();
        } catch (Exception e) {
            System.out.println("Exception capturée dans A : " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        A();
        System.out.println("Programme terminé normalement.");
    }
}