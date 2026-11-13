//Donats dos nombres enters positius a i b, calcula el resultat de realitzar la seva multiplicació a partir de sumes.
public class Exercici6 {
    public static void main(String[] args) {
    int a = Utils.llegirEnter("Introdueix numero" );
    int b = Utils.llegirEnter("Introdueix numero" );
    int producte = 0;

    //per assegurar que senta al bucle el minim de cops mierem qui es mes petit
    if (a > b) {
        int aux =a;
        a = b;
        b = aux;
    }
    for(int i = 0; i < b; i++){
        System.out.println(a);
        producte+=a;
    }
     System.out.println("la suma es igual:"+ " "+ a * b);
     Utils.borrarPantalla();
    }
}
