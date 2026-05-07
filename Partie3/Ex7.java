package Partie3;

public class Ex7 {

    public static <T extends Number> double somme(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }

    public static void main(String[] args) {

        System.out.println("Somme (Integer) : " + somme(4, 15));
        System.out.println("Somme (Double) : " + somme(10.1, 13.2));
        System.out.println("Somme (Float) : " + somme(5.5f, 4.5f));
        System.out.println("Somme (Long) : " + somme(500L, 200L));
    }
}