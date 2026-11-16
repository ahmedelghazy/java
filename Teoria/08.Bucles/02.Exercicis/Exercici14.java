//Dissenya un programa que donat un nombre enter, de l'1 al 10, et mostri la seva taula de multiplicar.
public class Exercici14 {
    public static void main(String[] args) {
        // multiplicacio amb el valor introduit
        /*
         * int nombre = Utils.llegirEnter("introdueix nombre enter de 1 a 10" );
         * for(int i = 1; i >= 10; i++){
         * System.out.println(nombre + "*" + i + "=" + (nombre * i) );
         * }
         */

        // mostrar totes les taules de multiplicar de 1 al 10
        //bucle que comença amb el primer nombre
        for (int i = 1; i <= 10; i++) {
            //bucle que fa el segon nombre
            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " * " + j + " = " + (i * j));
            }
        }
    }
}
