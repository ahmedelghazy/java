import java.util.Scanner;

public class Exercici10 {
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        System.out.print("Introdueix una nota: ");
        double nota = teclat.nextDouble();

         if (nota < 5) {
            System.out.println("Insuficient");
        } else if (nota < 6) {
            System.out.println("Suficient");
        } else if (nota < 7) {
            System.out.println("Bé");
        } else if (nota < 9) {
            System.out.println("Notable");
        } else if (nota < 10) {
            System.out.println("Excel·lent");
        } else {
            System.out.println("MH");
        }
    }
}   