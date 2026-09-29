//Demana a l'usuari l'alçada i l'amplada d'un rectangle, amb aquestes dades, calcula el perímetre del rectangle.

import java.util.Scanner;

public class Exercici3 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("Posa l'alçada i despres l'amplada");

        // declaro la variable i llegim el valor alçada i amplada
        double alçada = text.nextDouble();
        double amplada=text.nextDouble();

        double perimetre = 2 * (alçada+amplada); // fa el calcul per aconseguir el perimetre
        System.out.println(perimetre); // mostra el perimentre
    }
}
