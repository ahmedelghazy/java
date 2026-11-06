public class Exercici1 {
    public static void main(String[] args) {

        //Donats dos nombres enters n1 i n2 amb n1 < n2 , escriu tots els nombres enters dins l’interval [n1, n2] en ordre decreixent
        //funcio que escriu decreixenment des del n1 fijns al n2
        //rep com paramtere el uero incicial i el numero final a escriure

        //llegir els dos nombres enters introduits per teclat
        int numero1 = Utils.llegirEnter("Introdueix el primer nombre enter: ");
        int numero2 = Utils.llegirEnter("Introdueix el segon nombre enter: ");

        //fem el calcul
        System.out.println("intervals");
        for (int i = numero2; i >= numero1; i--) { // fem un bucle que comenci des de n2 i vagi decrementant fins a n1
             //mostrem el nombre actual
            System.out.println(i);
        }

    }
}
