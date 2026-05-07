package Partie2;

public class Ex5 {

    static class AuthentificationException extends RuntimeException {
        public AuthentificationException() {
            super("Identifiants incorrects");
        }
    }
    static void login(String username, String password) {
        if (!username.equals("admin") || !password.equals("12345")) 
            throw new AuthentificationException();
        System.out.println("Connexion réussie : " + username);
    }
    public static void main(String[] args) {
        String[][] tests = {
            {"admin", "12345"},
            {"admin", "KUFJ"},
            {"JHDG", "12345"}
        };

        for (String[] t : tests) {
            try {
                login(t[0], t[1]);
            } catch (AuthentificationException e) {
                System.out.println("[Erreur] " + e.getMessage());
            }
        }
    }
}