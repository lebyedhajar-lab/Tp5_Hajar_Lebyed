package Partie2;

public class Ex8 {
	
	static class ChampObligatoireException extends Exception {
        public ChampObligatoireException(String champ) {
            super("Champ obligatoire manquant : " + champ);
        }
    }
	
    static void validerFormulaire(String nom, String email) throws ChampObligatoireException {
        if (nom == null || nom.isEmpty()) throw new ChampObligatoireException("nom");
        if (email == null || email.isEmpty()) throw new ChampObligatoireException("email");
        System.out.println("Formulaire valide : " + nom + " | " + email);
    }

    public static void main(String[] args) throws ChampObligatoireException {
        String[][] tests = {
            {"hajar", "hajar@gmail.com"},
            {"", "hajar@gmail.com"},
            {"hajar", ""}
        };

        for (String[] t : tests) {
            try {
                validerFormulaire(t[0], t[1]);
            } catch (ChampObligatoireException e) {
                System.out.println("[Erreur] " + e.getMessage());
            }
        }
    }
}
