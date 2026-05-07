package Partie3;

interface Calcul<T> {
    T addition(T a, T b);
}

class CalculInteger implements Calcul<Integer> {
    public Integer addition(Integer a, Integer b) {
        return a + b;
    }
}

class CalculDouble implements Calcul<Double> {
    public Double addition(Double a, Double b) {
        return a + b;
    }
}

public class Ex3 {
    public static void main(String[] args) {

        CalculInteger calcInt = new CalculInteger();
        System.out.println("Addition (Integer) : " + calcInt.addition(5, 7));

        CalculDouble calcDouble = new CalculDouble();
        System.out.println("Addition (Double) : " + calcDouble.addition(12.56, 19.45));
    }
}