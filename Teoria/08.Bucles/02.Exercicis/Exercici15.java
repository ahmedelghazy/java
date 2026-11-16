//Donats dos nombres enters n1 i n2 amb n1 < n2 i un nombre enter x, escriu x nombres enters aleatoris dins l’interval [n1 , n2].
public class Exercici15 {
    public static void main(String[] args) {
        int n1 = Utils.llegirEnter("n1");
        int n2 = Utils.llegirEnter("n2");

        if (n1 < n2) {
            int random = Utils.generarNumeroAleatori(n1, n2);
        }
    }
}
