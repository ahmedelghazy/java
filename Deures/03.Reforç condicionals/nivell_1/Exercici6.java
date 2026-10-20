package nivell_1;
import java.util.Scanner;
/* programa que calculi un número enter aleatori entre 1 i 10. 
Després, li pregunti a l’usuari que l’endevini i li digui si l’ha encertat o si s’ha quedat per baix o per dalt de la solució. */
public class Exercici6 {
        public static Scanner teclat = new Scanner(System.in);

    public static int llegirNumero(String missatge) { //fem una funcio
           System.out.print(missatge);
           int numero = teclat.nextInt();

           return numero;
    }
    public static void main(String[] args) {
    //creem dos variables una amb la formula i altra amb el numero introduit
    int random = (int)((Math. random()*10) + 1);
    int invent = llegirNumero("Introdueix un numero inventat");
    if (random == invent) {
        System.out.println("correcte");
    }else{
        System.out.println("no, torna a intentaro");
    }
    }
}
