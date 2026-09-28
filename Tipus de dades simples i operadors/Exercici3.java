//Demana a l'usuari l'alçada i l'amplada d'un rectangle, amb aquestes dades, calcula el perímetre del rectangle.

import java.util.Scanner;

public class Exercici3 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("Posa l'alçada");
        System.out.println("Ara el amplada");
        double alçada;
        double amplada;
        alçada = text.nextDouble();
        amplada=text.nextDouble();
        amplada=text.nextDouble();
        amplada=text.nextDouble();
        amplada=text.nextDouble();
        double perimetre = alçada + amplada + amplada + amplada + amplada;
        System.out.println(perimetre);
    }
}
