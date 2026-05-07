package Partie2;

public class Ex4 {

    static class EmailInvalideException extends Exception {
        public EmailInvalideException(String email) {
            super("Email invalide : " + email);
        }
    }

    static class AgeInvalideException extends Exception {
        public AgeInvalideException(int age) {
            super("Age invalide : " + age + " (doit être >= 18)");
        }
    }
    static void inscrire(String email, int age) throws EmailInvalideException, AgeInvalideException {
        if (!email.contains("@")) throw new EmailInvalideException(email);
        if (age < 18) throw new AgeInvalideException(age);
        System.out.println("Inscription réussie : " + email + " | age : " + age);
    }

    public static void main(String[] args) {
        String[][] tests = {{"user@gmail.com", "34"}, {"invalidemail", "21"}, {"user2@gmail.com", "1"}};

        for (String[] t : tests) {
            try {
                inscrire(t[0], Integer.parseInt(t[1]));
            } catch (EmailInvalideException | AgeInvalideException e) {
                System.out.println("[Erreur] " + e.getMessage());
            }
        }
    }
}
