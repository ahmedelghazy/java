import java.util.Scanner;

// Programa que diu si has aprovat o suspès
public class Exercici4 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);

        // Demanem les dades
        System.out.println("Introdueix la nota de les tres activitats i després la de l'examen:");
        double nota1 = text.nextDouble();
        double nota2 = text.nextDouble();
        double nota3 = text.nextDouble();
        double examen = text.nextDouble();

        System.out.println("Ara les hores de la UF i el nombre de faltes injustificades:");
        int uf = text.nextInt();
        int faltes = text.nextInt();
        
    }
}