/*Escriu un programa que demani una quantitat en euros i faci la conversió 
    a dòlars americans. Prèviament, s’ha de demanar a l’usuari quants dòlars val un euro. */

import java.util.Scanner;

public class Exercici5 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("Programa que conversiona deuro a dolar");
        System.out.println("Posa alguna cuantitat");
        double euro;
        euro = text.nextDouble();
        double dolar = 1.14;
        double euro1 = euro * dolar;
        System.out.println("la convercio es de:" + euro1 + "dolares");

    }
}
