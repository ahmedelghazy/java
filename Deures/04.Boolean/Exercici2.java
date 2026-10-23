/* programa que ens demani per una hora concreta, la temperatura i els litres de pluja d'una població i segons 
això resoldre aquests petits problemes. */

import java.util.Scanner;

public class Exercici2 {
    public static Scanner teclat = new Scanner(System.in);

    public static double llegirNumero(String missatge) {
        System.out.print(missatge);
        double numero = teclat.nextDouble();
        return numero;
    }

    public static void main(String[] args) {
        double hora = llegirNumero("Introdueix l'hora: ");
        double temperatura = llegirNumero("Introdueix la temperatura: ");
        double litres = llegirNumero("Introdueix els litres de pluja: ");

        boolean temperatura1 = temperatura > 20 && litres < 2;
        boolean hora2 = !(hora > 22 || temperatura < 5);
        boolean hora3 = hora < 21 || (temperatura > 20 && litres < 0.5);

        System.out.println("Fa bon dia per sortir: " + temperatura1);
        System.out.println("Podem sortir segons l'hora i la temperatura: " + hora2);
        System.out.println("Podem sortir en bici: " + hora3);
    }
}
