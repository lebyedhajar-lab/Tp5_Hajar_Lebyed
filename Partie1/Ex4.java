package Partie1;

import java.util.Scanner;

public class Ex4 {
    public static int convertir(String chaine) {
        try {
            int nombre = Integer.parseInt(chaine);
            System.out.println("Conversion réussie : " + nombre);
            return nombre;
        } catch (NumberFormatException e) {
            System.out.println("Erreur : \""+chaine+"\" n'est pas un entier valide!");
            return -1;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Entrez une chaîne à convertir en entier :");
        String saisie = sc.nextLine();
        convertir(saisie);
        sc.close();
    }
}