//Escriu un programa que demani una quantitat en kilograms i faci la conversió a lliures.

import java.util.Scanner;

public class Exercici4 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("Posa una cauntitat de kilometres per fer la conversio a lliures");
        double k1;
        k1 = text.nextDouble();
        double conversio = 2.20462;
        double conversio1 = k1 * conversio;
        System.out.println("la conversio es" + conversio1);
        

    }
}
