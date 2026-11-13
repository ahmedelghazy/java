//Donat un nombre enter positiu, calcula el nombre de xifres que té.
public class Exercici8 {
    public static int nombreXifres(int nombre) {
        int xifres = 0;
        while (nombre > 0) {
            nombre = nombre / 10; // quitamos la última cifra
            xifres++;
        }
        return xifres;
    }

    public static void main(String[] args) {
        int nombre = Utils.llegirEnter("introdueix un nombre");
        System.out.println(nombreXifres(nombre));
    }
}



