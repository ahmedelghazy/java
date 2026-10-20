package nivell_1;
import java.util.Scanner;
//programa que demani l’edat a l’usuari i digui si pot votar o no.
public class Exercici5 {
    public static Scanner teclat = new Scanner(System.in);

    public static int llegirNumero(String missatge) { //fem una funcio
           System.out.print(missatge);
           int numero = teclat.nextInt();

           return numero;
    }
    public static void main(String[] args) {
        int edad = llegirNumero("introdueix la teva edad");
        if (edad >= 18) {
            System.out.println("pots votar");
        }else{
            System.out.println("No");
        }
    }
}
