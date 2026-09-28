import java.util.Scanner;

public class Exercici6 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        final double IVA = 0.21;

        System.out.println("Introdueix el preu sense IVA d'una unitat:");
        double preu = text.nextDouble();

        System.out.println("Ara el nombre d'unitats comprades:");
        int unitats = text.nextInt();

        double base = preu * unitats;
        double importIva = base * IVA;
        double total = base + importIva;

        System.out.println("L'import total amb IVA és de " + total + " €");

    }
}