//Fer un programa que triï a l'atzar un número entre 0 i 100
/*Un cop el tingui anirà demanant valors a l'usuari i li donarà pistes si el número és major o menor,
fins que l'usuari encerti el número o es cansi,
per això li preguntarem si vol seguir concursant cada vegada que falli. */
public class Exercici17 {
    public static void main(String[] args) {
        int random = Utils.generarNumeroAleatori(0, 100); // funcio generar numero aleatori
        int demanar = 0;
        String rendirse = "si";

        while (demanar != random) { // bucle per a que introdueixi el numero
            demanar = Utils.llegirEnter("introdueix el nombre");
            rendirse = Utils.llegirString("et rendeixes si / no");
            if (rendirse.equals("si")) {
                System.out.println("el numero random era:" + random);
                // si es major o menor
                if (demanar < random) {
                    System.out.println("es mes gran");
                } else {
                    System.out.println("es mes petit");
                }
            }
        }
        /*int numeroaleatori = Utils.generarNumeroAleatori(1, 10);
        do {
            //llegir el numero
            int numero = Utils.llegirEnter("numero:" );
            if (numero == numeroaleatori) {

            }
        } while (numero != numeroaleatori && continuar.equals("si"));
        //vol continuar
            String continuar = Utils.llegirString("continuar?");
            if (numero < numeroaleatori) {
                System.out.println("es mes petiti");
            }else{
                System.out.println("es mes gran");
            }*/
}
}
