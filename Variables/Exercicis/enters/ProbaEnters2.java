
/* exemple que llegeix dos numeros enters de tecalt i els mostra per la consola */

import java.util.Scanner;

    public class ProbaEnters2 {
    public static void main(String[] args) {
        // crea un now ecanner vinculat al teclat
        Scanner tecalt = new Scanner(System.in);
         // llegeix dos valors enters del teclar i escriu els valors la consola
        int x, y; // declaracio multiple: declara dos variables a la mateixa linea
        System.out.println("Hola benvolgut al prigarma de prva");
        // llegeix el valor de x de teclat
        System.out.println("escrius valors de x");
        x = tecalt.nextInt();
        // llegeix el valor de y de teclat
        System.out.println("Intridueix el valor de i");
        y = tecalt.nextInt();
        // escriu els dos vaños `per la consola
        System.out.println("x=1" + x);
        System.out.println("y=" + y);
        System.out.println("aquesta es la suma" + (x+y));
        System.out.println("aquesta es la multiplicacio" + x*y);

        







        
    }
}
