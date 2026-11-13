//Llegeix una seqüència de nombres enters acabada en zero i escriu si hi ha més nombres positius que negatius.
public class Exercici12 {
public static void main(String[] args) {
    int numero = 0;
    int positiu = 0;
    int negatiu = 0;
    do {
     numero = Utils.llegirEnter("introdueix numero (0 per acabar)");
     if (numero == 0) {
        numero++;
     }
    } while (numero != 0);
    if (positiu > negatiu) {
        System.out.println("hi ha mes posisitus");

    }else if (negatiu > positiu) {
        System.out.println("hi ha mes negatius");
    }

}
}
