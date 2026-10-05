/*
Escriu un algorisme que donats 3 enters 
que representen hores, minuts i segons (que els llegim de teclat), doni el resultat equivalent en segons. */

import java.util.Scanner;

public class Exercici13 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("Escriu tres enters que representin hores , minuts , segons");
        int hores = text.nextInt();
        int minuts = text.nextInt();
        int segons = text.nextInt();
        int hores_segons = hores * 3600;
        int minuts_segons = minuts * 60;
        System.out.println("les hores a segons son:\n" + hores_segons + "\nsegons" + "\nde minuts a segons son:\n" + minuts_segons + "\nsegons" + "i els segons son\n" + segons);
        
        //variant 2
        System.out.println("introdueix els minuts");
        final double MINUTS1 = text.nextInt();
        final double MINUTS2 = 10.080; 
        double setmana = minuts / MINUTS2;
        final int minuts3 = 1440;
        double dias = MINUTS1 / minuts3;
        System.out.println(setmana);
        System.out.println(dias);
        System.out.println(MINUTS1);

}
}