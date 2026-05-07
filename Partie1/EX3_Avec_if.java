package Partie1;

import java.util.Scanner;

public class EX3_Avec_if {

    public static void main(String[] args) {

        int[] tableau = {1, 2, 3, 4, 5,6};
        Scanner sc = new Scanner(System.in);

        System.out.println("Entrez un index (0 à 5) :");
        int index = sc.nextInt();

        if (index >= 0 && index < tableau.length) {
            System.out.println("Valeur à l'index " + index + " : " + tableau[index]);
        } else {
            System.out.println("Erreur : index invalide ! Choisissez entre 0 et 5.");
        }
        sc.close();
    }
}