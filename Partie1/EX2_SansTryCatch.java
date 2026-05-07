package Partie1;

public class EX2_SansTryCatch {

    public static void afficherLongueur(String chaine) {
        if (chaine == null) {
            System.out.println("Erreur : la chaîne est null !");
        } else {
            System.out.println("Longueur : " + chaine.length());
        }
    }

    public static void main(String[] args) {
        afficherLongueur("Bonjour");   
        afficherLongueur(null);     
        afficherLongueur("");
    }
}


