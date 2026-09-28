/*Exemple de una constant que declara una constant */
package Constant;

import java.util.Scanner;

public class ProbaConstant {
    public static void main(String[] args) {
        final int IVA = 21;
        System.out.println(IVA);
    Scanner teclat = new Scanner(System.in);
    System.out.println("Introdueix un numero que debres es multipilacara amb el iva");
    int a;
    a = teclat.nextInt();
    System.out.println("el resultat es" + a*IVA);
    }
    
}
