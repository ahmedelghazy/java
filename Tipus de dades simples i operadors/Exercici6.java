//Escriu un programa que calculi l'import total d'una compra. 
import java.util.Scanner;

public class Exercici6 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        final double IVA = 0.21; //creem variable iva

        System.out.println("Introdueix el preu sense IVA d'una unitat:");
        double preu = text.nextDouble(); // llegirem el preu

        System.out.println("Ara el nombre d'unitats comprades:");
        int unitats = text.nextInt(); // legirem les unitats

        double total = preu * unitats;
        double importIva = total * IVA;
        double total1 = total + importIva;

        System.out.println("L'import total amb IVA és de: %.2f" + total + " €");

    }
}