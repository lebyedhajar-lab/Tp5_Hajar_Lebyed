package Partie3;

import java.util.List;
import java.util.Arrays;

public class Ex11 {
	 static void afficherListe(List<?> liste) {
	     for (Object element : liste) {
	         System.out.print(element + " ");
	     }
	     System.out.println();
	 }
public static void main(String[] args) {
	 List<String> mots = Arrays.asList("Java", "Python", "C++");
     List<Integer> nombres = Arrays.asList(10, 20, 30);
     List<Double> decimaux = Arrays.asList(1.5, 2.7, 3.9);
     afficherListe(mots);
     afficherListe(nombres);
     afficherListe(decimaux);
 }
}
	      
