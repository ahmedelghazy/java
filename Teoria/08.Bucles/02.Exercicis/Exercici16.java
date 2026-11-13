public class Exercici16 {
    public static void main(String[] args) {
        /*Fer un programa en el qual l'usuari vagi inserint números i cada vegada que insereix un número demani si en vol inserir més.
        Quan l'usuari acabi d'inserir els números, mostrar la suma de tots els números inserits. */

        //creem les variables
        int num = 0;
        int suma = 0;
        suma = suma + num;

        //fem el bucle while per anar sumant els numeros fins que l'usuari introdueixi 0
        do {
             num = Utils.llegirEnter("Introdueix un número: ");
        } while (num != 0);
           num = Utils.llegirEnter("Introdueix un número o 0 per acabar: ");
        if (num == 0) {
            suma +=num;
        }
       /* while(num != 0) {
            num = Utils.llegirEnter("Introdueix un número o 0 per acabar: ");
            suma = suma + num;
        }*/

        //mostrem la suma de tots els numeros inserits
        System.out.println("La suma de tots els números inserits és: " + suma);
    }
}
