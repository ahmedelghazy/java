/*Llegeix una seqüència de nombres no negatius acabada en 0
(fins que l'usuari introdueixi un 0), i escriu la mitjana aritmètica dels nombres entrats. */
public class Exercici10 {
    public static void main(String[] args) {
        int numeros = Utils.llegirEnter("introdueix un numero"); //demanem el primer numero per a despres fer el buvcle
        while (numeros != 0) {
            numeros = Utils.llegirEnter("introdueix numeroso o 0 per acabar");
            if (numeros == 0) {
                double mitjana = (numeros + numeros) / numeros;
                System.out.println("la mitjana aritmetica es de" + " " + mitjana);
            }
        }
    }
}
