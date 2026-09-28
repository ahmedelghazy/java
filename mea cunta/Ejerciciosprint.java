import java.util.Scanner;

public class Ejerciciosprint {
    public static void main(String[] args) {
        System.out.println("hola mon");
        //ex1:
        System.out.println("Ahmed El Ghazy");
        //ex2:
        System.out.println("Ahmed El Ghazy\n" + "El Ghazy");
        //ex3:
        Scanner teclat = new Scanner(System.in);
        System.out.println("rescorda que nomes pots posar enters");
        int x;
        int y;
        x = teclat.nextInt();
        y = teclat.nextInt();
        System.out.println("hara tindras la suma, multiplicacio,diviso,resta,residu dels valors");
        System.out.println("la suma es \n" + x+y);
        System.out.println("la resta es\n" + (x-y));
        System.out.println("la multiplicacio es\n" + x*y);
       

        
    }
    
}