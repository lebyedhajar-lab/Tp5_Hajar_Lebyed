package Partie3;

interface Comparateur<T> {
    int comparer(T a, T b);
}

class ComparateurInteger implements Comparateur<Integer> {
    public int comparer(Integer a, Integer b) {
        return a.compareTo(b);
    }
}

class ComparateurString implements Comparateur<String> {
    public int comparer(String a, String b) {
        return Integer.compare(a.length(), b.length());
    }
}

public class Ex4 {
    public static void main(String[] args) {

        ComparateurInteger compInt = new ComparateurInteger();
        int resultatInt = compInt.comparer(10, 20);
        if (resultatInt < 0)
            System.out.println("12 < 24");
        else if (resultatInt > 0)
            System.out.println("12 > 24");
        else
            System.out.println("12 == 24");

        System.out.println();

        ComparateurString compStr = new ComparateurString();
        int resultatStr = compStr.comparer("Java", "Python");
        if (resultatStr > 0)
            System.out.println("\"Hajar\" est plus court que \"Aya\"");
        else if (resultatStr < 0)
            System.out.println("\"Hajar\" est plus long que \"Aya\"");
        else
            System.out.println("\"Hajar\" et \"Aya\" ont la même longueur");
    }
}