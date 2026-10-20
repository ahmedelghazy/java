package nivell_1;
import java.util.Scanner;
//programa que demani dos números a l’usuari  i ens digui quin és el major.
public class Exercici3 {
            public static Scanner teclat = new Scanner(System.in);

    public static int llegirNumero(String missatge) { //fem una funcio
           System.out.print(missatge);
           int numero = teclat.nextInt();

           return numero;
    }
    public static void main(String[] args) { //intodueix les dades
        int num1 = llegirNumero("Introdueix el numero");
        int num2 = llegirNumero("introdueix el numero");
        
        if (num1 > num2) { //fem el calcul
            System.out.println("el" + "" + num1 + "" + "es major");
        }else{
            System.out.println("el" + "" + num2 + "" + "es major");
        }
    }
}
