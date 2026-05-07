package Partie3;

class Boite<T> {
    private T contenu;
    public void setContenu(T contenu) {
        this.contenu = contenu;
    }

    public T getContenu() {
        return contenu;
    }

    public void afficher() {
        System.out.println("Contenu de la boite : " + contenu);
    }
}

public class Ex1 {
    public static void main(String[] args) {

        Boite<String> boiteString = new Boite<>();
        boiteString.setContenu("Bonjour!");
        boiteString.afficher();
        System.out.println("Type : String -> " + boiteString.getContenu());

        System.out.println();

        Boite<Integer> boiteInteger = new Boite<>();
        boiteInteger.setContenu(42);
        boiteInteger.afficher();
        System.out.println("Type : Integer -> " + boiteInteger.getContenu());
    }
}