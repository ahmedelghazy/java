public class Exercici11 {
    public static void main(String[] args) {
        // Comptadors d'alumnes per cada qualificació
        int MD = 0, I = 0, S = 0, B = 0, N = 0, Ex = 0;

        double nota = Utils.llegirDecimal("Nota (-1 per acabar)");

        // Repetim fins que l'usuari escrigui -1 (valor sentinella)
        while (nota != -1) {

            if (nota < 3) {
                MD++;
            } else if (nota < 5) {
                I++;
            } else if (nota < 6) {
                S++;
            }else if (nota < 7) {
             B++;
            }else if (nota < 9) {
                N++;
            } else {
                Ex++;
            }

            nota = Utils.llegirDecimal("Nota (-1 per acabar)");
        }

        // Mostrem el recompte final de cada qualificació
        System.out.println("MD: " + MD);
        System.out.println("I: " + I);
        System.out.println("S: " + S);
        System.out.println("B: " + B);
        System.out.println("N: " + N);
        System.out.println("Ex: " + Ex);
    }
}