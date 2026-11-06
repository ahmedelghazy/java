public class Exercici2 {
    public static void main(String[] args) {
        // Donats dos nombres enters n1 i n2 amb n1 < n2, escriu les arrels quadrades
        // dels nombres enters dins l'interval [n1, n2] en ordre creixent.

        // llegir nombre s enters introduits per teclat
        int numero1 = Utils.llegirEnter("Introdueix el primer nombre enter: ");
        int numero2 = Utils.llegirEnter("Introdueix el segon nombre enter: ");
        // fer els caluls
        for (int i = numero1; i <= numero2; i++) { // fem un bucle que comenci des de n1 i vagi incrementant fins a n2
            // mostrem el nombre actual
            System.out.printf("La arrel quadrada de %d es: %.2f%n", i, Math.sqrt(i));
        }
    }
}