package Partie3;

class Vehicule<T> {
    T vitesse;    public Vehicule(T vitesse) {
        this.vitesse = vitesse;
    }
    public T getVitesse() {
        return vitesse;
    }
}
class Voiture<T> extends Vehicule<T> {
    String marque;

    public Voiture(T vitesse, String marque) {
        super(vitesse);
        this.marque = marque;
    }

    public void afficher() {
        System.out.println("Marque : " + marque + " | Vitesse : " + vitesse);
    }
}

public class Ex9 {
    public static void main(String[] args) {
        Voiture<Integer> v1 = new Voiture<>(120, "Dacia");
        Voiture<Double> v2 = new Voiture<>(220.5, "G-Class Mercidess");
        Voiture<String> v3 = new Voiture<>("Rapide", "Ferrari");

        v1.afficher();
        v2.afficher();
        v3.afficher();
    }
}