package Partie1;

import java.util.Scanner;

public class EX3_AvecTryCatch {

    public static void main(String[] args) {

        int[] tableau = {1, 2, 3, 4, 5, 6};
        Scanner sc = new Scanner(System.in);
        
        try {
            System.out.println("Entrez un index (0 à 5) :");
            int index = sc.nextInt();
            System.out.println("Valeur à l'index " + index + " : " + tableau[index]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erreur : index hors limites !");
        } catch (Exception e) {
            System.out.println("Erreur : saisie invalide !");
        } finally {
            sc.close();
        }
    }
}
