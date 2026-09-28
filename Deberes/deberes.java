package Deberes;
import java.util.Scanner;

/**
 * deberes
 */
public class deberes {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        int a;
        String text;
        a = teclat.nextInt();
        text = teclat.next();
        System.out.println(a + ";" + text);
    }
}