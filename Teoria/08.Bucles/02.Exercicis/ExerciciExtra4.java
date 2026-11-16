public class ExerciciExtra4 {
    public static void main(String[] args) {

        int n1 = Utils.llegirEnter("valor");
        char caracter = '*';
        //valor
        for (int i = 1; i <= n1; i++) {
            // espais a l'esquerra
            for (int j = 1; j <= n1; j++) {
                System.out.print(' ');
            }
            // asteriscs
            for (int j = 1; j <= 2; j++) {
                System.out.print(caracter);
            }
            System.out.println();
        }
    }
}