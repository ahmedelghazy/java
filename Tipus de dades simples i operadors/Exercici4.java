//Escriu un programa que demani una quantitat en kilograms i faci la conversió a lliures.

import java.util.Scanner;

public class Exercici4 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        final double conversio = 2.20462; // factor de convercio.
        System.out.println("Posa una cauntitat de kilometres per fer la conversio a lliures");
        double k1; //Creeem varable kilometre
        k1 = text.nextDouble(); // llegim el valor
        double conversio1 = k1 * conversio; // fem el calcul de la convercio
        System.out.println("la conversio es" + conversio1 + "lliures");
        

    }
}
