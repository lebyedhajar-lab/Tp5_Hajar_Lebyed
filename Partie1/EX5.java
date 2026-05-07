package Partie1;

public class EX5 {
    public static double racineCarree(int x) {
        if (x < 0) {
            throw new IllegalArgumentException(
                "Erreur : Impossible de calculer la racine carrée d'un nombre négatif ("+x+")!"
            );
        }
        return Math.sqrt(x);}
    
    public static void main(String[] args) {
        try {
            System.out.println("Racine de 49 : " + racineCarree(49));
            System.out.println("Racine de 0 : " + racineCarree(0));
            System.out.println("Racine de -36 : " + racineCarree(-36));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}