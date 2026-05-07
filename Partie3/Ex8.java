package Partie3;

public class Ex8 {

    static class Animal<T> {
        T nom;
        public Animal(T nom) {
            this.nom = nom;
        }
        public void afficher() {
            System.out.println("Animal : "+nom);
        }
    }
    static class Chien extends Animal<String> {
        public Chien(String nom) {
            super(nom);
        }
        public void afficher() {
            System.out.println("Chien : "+nom);
        }
    }
    public static void main(String[] args) {
        Animal<String> a1 = new Animal<>("Chat");
        Animal<Integer> a2 = new Animal<>(45);
        Chien a3 = new Chien("PERO");

        a1.afficher();
        a2.afficher();
        a3.afficher();
    }
}
