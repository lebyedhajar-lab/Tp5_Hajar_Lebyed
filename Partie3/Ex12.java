package Partie3;

import java.util.*;

public class Ex12 {
    public static void afficherNombres(List<? extends Number> liste) {
        for (Number n : liste) System.out.println(n);
    }

    public static void main(String[] args) {
        afficherNombres(List.of(1, 2, 3));   
        afficherNombres(List.of(1.5, 2.5, 3.0));
    }
}