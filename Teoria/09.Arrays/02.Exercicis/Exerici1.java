public class Exerici1 {
    // Guardar en un array els 20 primers nombres parells.

    // funcio que genra 20 numeros
    public static void numerosAleatoris(int[] numeros) {

        for (int i = 0; i < 20; i++) {
            int aleatori = Utils.generarNumeroAleatori(1, 20);
        }
    }

    // funcio que escriu els vint nuemros
    public static void escriureElsVint(int[] numeros) {
        // recorrer els 20 nombres i pintar nomes els que es multipliquen per 2
        for (int i = 0; i < numeros.length; i++) {
             System.out.println(numeros[i] = i * 2);

        }
    }

    public static void main(String[] args) {
        // declarar una array de 20 cel·les
        int[] numeros = new int[20];

        escriureElsVint(numeros);
    }
}
