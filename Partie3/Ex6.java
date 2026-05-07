package Partie3;

public class Ex6 {

    public static <T> void afficherTableau(T[] tableau) {
        System.out.print("Tableau : [");
        for (int i = 0; i < tableau.length; i++) {
            System.out.print(tableau[i]);
            if (i < tableau.length - 1)
                System.out.print(", ");
        }
        System.out.println("]");
    }

    public static <T> T getPremier(T[] tableau) {
        if (tableau == null || tableau.length == 0) {
            throw new IllegalArgumentException("Le tableau est vide ou null");
        }
        return tableau[0];
    }

    public static void main(String[] args) {
    	
        String[] noms = {"Hajar", "Chaymae", "Meryem"};
        afficherTableau(noms);
        System.out.println("Premier élément : " + getPremier(noms));

        System.out.println();

        Integer[] nombres = {1,2,3,4};
        afficherTableau(nombres);
        System.out.println("Premier élément : " + getPremier(nombres));

        System.out.println();

        Double[] prix = {9.1, 23.2, 15.9};
        afficherTableau(prix);
        System.out.println("Premier élément : " + getPremier(prix));
    }
}