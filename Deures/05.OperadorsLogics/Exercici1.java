import java.util.Scanner;
//programa que demani 2 números i digui si els dos són parells, o un o els dos són senars.
public class Exercici1 {
            public static Scanner teclat = new Scanner(System.in);

    public static int llegirNumero(String missatge) { //fem una funcio
           System.out.print(missatge);
           int numero = teclat.nextInt();

           return numero;
    }
    public static void main(String[] args) {
        int num1 = llegirNumero("Introdueix numero 1");
        int num2 = llegirNumero("introdueix numero2");
        if (num1%2== 0 && num2%2==0) {
            System.out.println("es parell");
        
        }else{
            System.out.println("es senar");
        }
    }
}
