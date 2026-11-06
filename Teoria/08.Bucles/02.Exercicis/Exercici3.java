public class Exercici3 {
    public static void main(String[] args) {
        /*
         * Donats dos nombres enters positius n1 i n2 amb
         * n1 < n2, escriu tots els nombres enters que són múltiples de n1 més petits o
         * iguals a n2 en ordre creixent.
         */

        // llegir els nombres enters positius introduits per teclat
        int num1 = Utils.llegirEnter("Introdueix el primer nombre enter: ");
        int num2 = Utils.llegirEnter("Introdueix el segon nombre enter: ");

        // comprovar que n1 es mes petit que n2
        if (num1 < num2) {
            // fer el calcul
            for (int i = num1; i <= num2; i++) {
                // comprovem si el nombre actual es multiple de n1
                if (i % num1 == 0) {
                    System.out.print(i);
                }
            }
        } else {
            System.out.println("Error: n1 ha de ser menor que n2.");
        }
    }
}
