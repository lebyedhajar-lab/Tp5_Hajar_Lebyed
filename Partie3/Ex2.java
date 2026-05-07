package Partie3;

class Paire<T, U> {
    private T premier;
    private U second;

    public Paire(T premier, U second) {
        this.premier = premier;
        this.second = second;
    }

    public T getPremier() {
        return premier;
    }

    public U getSecond() {
        return second;
    }

    public void afficherPaire() {
        System.out.println("Paire : (" + premier + ", " + second + ")");
    }
}

public class Ex2 {
    public static void main(String[] args) {
    	
        Paire<String, Integer> p1 = new Paire<>("Age", 21);
        p1.afficherPaire();

        Paire<String, String> p2 = new Paire<>("Nom", "hajar");
        p2.afficherPaire();

        Paire<Integer, Double> p3 = new Paire<>(2,2.5);
        p3.afficherPaire();
    }
}