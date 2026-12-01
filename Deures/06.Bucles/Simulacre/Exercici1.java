public class Exercici1 {
    public static void main(String[] args) {

        int menu = 0;
        int suma = 0;
        int pizza = 0;
        int hambur = 0;
        int amanida = 0;
        int pasta = 0;

        if (menu == 5) {
            System.out.println();
        }

        while (menu != 5) {
            System.out.println("--MENU DEL DIA--");
            System.out.println("     1. Pizza");
            System.out.println("     2. Hamburgesa");
            System.out.println("     3. Amanida");
            System.out.println("     4. Pasta");
            System.out.println("     5. Sortir");
            menu = Utils.llegirEnter("selecciona plat: ");

            switch (menu) {
                case 1:
                    pizza++;
                    break;
                case 2:
                    hambur++;
                    break;
                case 3:
                    amanida++;
                    break;
                case 4:
                    pasta++;
                    break;

            }
            System.out.println("1. pizza:" + pizza);
            System.out.println("1. Hamburgesa:" + hambur);
            System.out.println("1. amanida:" + amanida);
            System.out.println("1. pasta:" + pasta);
        }

        Utils.borrarPantalla();
    }
}
