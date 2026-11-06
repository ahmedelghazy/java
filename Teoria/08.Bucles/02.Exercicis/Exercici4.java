public class Exercici4 {
    public static void main(String[] args) {
 //Donat un nombre enter positiu, escriu els seus divisors positius.
         int num1 = Utils.llegirEnter("Introdueix el primer nombre enter: ");
         System.out.println("Els divisors positius de " + num1 + " són:");
         for (int i = 1; i <= num1; i++) {
             if (num1 % i == 0) {
                 System.out.println(i);

             }

         }

    }
}
