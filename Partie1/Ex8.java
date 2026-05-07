package Partie1;

public class Ex8 {

    public static void verifierAge(int age) throws Exception {
        if (age < 18) {
            throw new Exception("Erreur : vous êtes mineur !");
        }
        System.out.println("Accès autorisé :");
    }

    public static void main(String[] args) {
        int[] ages = {13, 19, 11, 23};

        for (int age : ages) {
            try {
                verifierAge(age);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}