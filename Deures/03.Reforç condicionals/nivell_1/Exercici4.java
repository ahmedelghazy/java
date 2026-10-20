package nivell_1;
import java.util.Scanner;
//programa que demani un any i digui si és un any bixest o no
public class Exercici4 {
                public static Scanner teclat = new Scanner(System.in);

    public static int llegirNumero(String missatge) { //fem una funcio
           System.out.print(missatge);
           int numero = teclat.nextInt();

           return numero;
    }
 public static void main(String[] args) { //demanem l'any
    int any = llegirNumero("introdueix el any"); 
    if (any % 400 == 0) {
        System.out.println("Es bisiest");
    }else{
        System.out.println("no es bisiest");
    }
 }   
}
