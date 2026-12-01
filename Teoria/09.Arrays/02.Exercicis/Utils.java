import java.util.Scanner;

public class Utils {
    static Scanner teclat = new Scanner(System.in);

    // Funcio per llegir enter
    public static int llegirEnter(String missatge) {
        System.out.print(missatge);
        return teclat.nextInt();
    }

    // Funcio que llegeix un numero decimal de teclat
    public static double llegirDecimal(String missatge) {
        System.out.print(missatge);
        return teclat.nextDouble();
    }

    // Declarem funcio llegir char
    public static char llegirChar(String missatge) {
        System.out.print(missatge);
        return teclat.next().toLowerCase().charAt(0);
    }

    // Declarem funcio string
    public static String llegirString(String missatge) {
        System.out.print(missatge);
        return teclat.next();
    }

    // Declarem funció que llegeix una paraula de teclat
    public static String llegirParaula(String missatge) {
        System.out.print(missatge);
        return teclat.next();
    }

     // Declarem funció que llegeix una frase de teclat
    public static String llegirFrase(String missatge) {
        System.out.print(missatge);
        return teclat.nextLine();
    }

    // Funcio que borra la pantalla
    public static void borrarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    // Funció que genera un número aleatori dintre del rang [minim, maxim]
    public static int generarNumeroAleatori(int minim, int maxim){
        return (int)(Math.random()*(maxim - minim + 1) + minim);
    
    }


}
