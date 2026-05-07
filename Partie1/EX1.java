package Partie1;

import java.util.InputMismatchException;
import java.util.Scanner;

class Calcul {
    int a, b;
    public Calcul(int a, int b) {
        this.a = a;
        this.b = b;
    }
    public int division() {
        if (this.b == 0) 
            throw new ArithmeticException("Division par zéro interdite !");
        return this.a / this.b;}
    }

public class EX1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Entrez le premier entier :");
            int a = sc.nextInt();
            System.out.println("Entrez le deuxième entier :");
            int b = sc.nextInt();
            Calcul cal = new Calcul(a, b);
            int res = cal.division();
            System.out.println("Résultat : " + a + " / " + b + " = " + res);

        } catch (ArithmeticException e1) {
            System.out.println("Erreur : " + e1.getMessage());
        } catch (InputMismatchException e2) {
            System.out.println("Erreur : saisie invalide, veuillez entrer un entier !");
        } finally {
            sc.close();
        }
    }
}