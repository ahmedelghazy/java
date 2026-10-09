import java.util.Scanner;

public class ProbaString {
    public static void main(String[] args) {
// programa de proba de variables string
        Scanner teclat = new Scanner(System.in);
// declarar una variable string i li dona valor inicial
        String c1 = "Prog";
        System.out.println("Introdueix un String");
        System.out.println(c1);
        String c2;
        c2 = teclat.next();
        System.out.println("c2:" + c2);
// String buit
        String c3 = "";
        System.out.println("-" + c3 + "-");
// operador de concatencaio +
        String c4 = "Prog" + "" + c2;
        System.out.println(c4);
//Crear string com objecte
        String c5 = new String("Soc un objecte");
        System.out.println(c5);
       

    }
}
