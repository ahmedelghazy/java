package Strings_chars;
import java.util.Scanner;
/*programa que demani dos números i una lletra. 
Si la lletra és "s" : els suma, si és "r": els resta, si la lletra és "m": multiplica i si la lletra és "d": els divideix. */
public class Exercici2 {
    public static void main(String[] args) {
    Scanner text = new Scanner(System.in);
    System.out.println("introdueix dos numeros i una lletra");
    int num1 = text.nextInt();
    int num2 = text.nextInt();
    String lletra = text.next();

    if (lletra.equals("s")) {
        System.out.println(num1 + num2);
    }else if (lletra.equals("r")) {
        System.out.println(num1 - num2);
    }else if (lletra.equals("m")) {
        System.out.println(num1 * num2);
    }else if (lletra.equals("d")) {
        System.out.println(num1 / num2);
        if (num2 == 0) {
            System.out.println("no es pot dividir per zero");
        }else{
            System.out.println(num1 + num2);
        }

    }

}
}
