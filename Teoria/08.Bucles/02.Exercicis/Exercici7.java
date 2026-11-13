/*Donats el primer número, la diferència i el nombre de números d'una progressió aritmètica,
 escriu els seus elements, la seva suma i la seva mitjana aritmètica.  */
public class Exercici7 {
public static void main(String[] args) {
    int num1 = Utils.llegirEnter("numero1");
    int difer = Utils.llegirEnter("la diferencia ");
    int nommbre_numeros = Utils.llegirEnter("nombre de nuemros");
    int suma = 0;

    System.out.println("Elements");
    for(int i=0; i < nommbre_numeros; i++){
        if (i > 0) {
            System.out.print(num1 + " ");
            suma += num1;
            num1 += difer;
        }
    }
        System.out.println();
        System.out.println("Suma: " + suma);
        System.out.println("Mitjana aritmètica: " + suma / nommbre_numeros);

}
}
