package Deberes;
import java.util.Scanner;
public class deberes3 {
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        String nom;
        int edad;
        System.out.print("introdueix el teu nom i l'edad");
        edad= teclat.nextInt();
        nom = teclat.next(); //lo que fa esque llegeix tota la lina cosa que el next no fa per culpa dels espais
        System.out.println("la teva edad es" +  edad);
        System.out.println("El teu nom es:" + nom);

    }
}
//programa que llegeixi l'edad i despres el nom:
