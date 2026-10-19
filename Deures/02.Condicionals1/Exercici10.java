import java.util.Scanner;
//programa que demani una nota numèrica i digui a quin rang de nota es troba.
public class Exercici10 {
    public static Scanner teclat = new Scanner(System.in);

    public static double llegirNumero(String missatge) { //fem una funcio
           System.out.print(missatge);
           int numero = teclat.nextInt();

           return numero;
    }
    public static void main(String[] args) {

        double nota = llegirNumero("introdueix la nota"); //introdueix les dades


         if (nota < 5) { //fem el calcul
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