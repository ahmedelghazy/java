//programa que llegeixi el nom i despres ledad

import java.util.Scanner;

public class Deberes2 {
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        String nom;
        int edad;
        System.out.print("introdueix el teu nom i l'edad");
        nom = teclat.next();
        edad = teclat.nextInt();
        System.out.println("el teu nom es\n" + nom +  "i tens\n" + edad + "_" + "añs");

    }
}
