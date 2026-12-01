

public class Exercici2 {
    public static void main(String[] args) {
        int tirada = 6;
        int numeroTirades = 0;
        int vistes = 0;

        while (tirada > 0) {
            int random = Utils.generarNumeroAleatori(1, 6);
            numeroTirades++;
            System.out.println("Cara: " + random);

            vistes += random;
            tirada--;
            System.out.println("Cares que queden per sortir: " + tirada);

            if (tirada > 0) {
                Utils.llegirfraseString("Prem tecla per continuar");
            }
        }

        System.out.println("No queden cares per a sortir");
        System.out.println("Número de tirades: " + numeroTirades);

        Utils.borrarPantalla();
    }
}