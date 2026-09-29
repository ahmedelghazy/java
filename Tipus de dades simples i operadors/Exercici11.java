//Progrma percalcular iva de 3 prodctes mes total amb iva i sin
import java.util.Scanner;

public class Exercici11 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        double iva = 0.21;

        System.out.println("Preu del producte 1:");
        double preu1 = text.nextDouble();
        System.out.println("Quantitat del producte 1:");
        int quantitat1 = text.nextInt();

        System.out.println("Preu del producte 2:");
        double preu2 = text.nextDouble();
        System.out.println("Quantitat del producte 2:");
        int quantitat2 = text.nextInt();

        System.out.println("Preu del producte 3:");
        double preu3 = text.nextDouble();
        System.out.println("Quantitat del producte 3:");
        int quantitat3 = text.nextInt();

        double total1 = preu1 * quantitat1;
        double total2 = preu2 * quantitat2;
        double total3 = preu3 * quantitat3;

        double totalSenseIva = total1 + total2 + total3;
        double totalAmbIva = totalSenseIva + totalSenseIva * iva;

        System.out.println ("Producte 1 amb IVA: " + (total1 + total1) * iva);
        System.out.println("Producte 2 amb IVA: " + (total2 + total2) * iva);
        System.out.println("Producte 3 amb IVA: " + (total3 + total3) * iva);
        System.out.println("Total sense IVA: " + totalSenseIva);
        System.out.println("Total amb IVA: " + totalAmbIva);
    }
}