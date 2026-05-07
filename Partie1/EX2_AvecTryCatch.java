package Partie1;

public class EX2_AvecTryCatch {

    public static void afficherLongueur(String chaine) {
        try {
            System.out.println("Longueur : " + chaine.length());
        } catch (NullPointerException e) {
            System.out.println("Erreur : la chaîne est null ! ");
        }
    }

    public static void main(String[] args) {
        afficherLongueur("Bonsoir");  
        afficherLongueur(null);    
        afficherLongueur("");  
    }
}


