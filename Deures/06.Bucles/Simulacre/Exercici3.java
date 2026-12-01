public class Exercici3 {
    public static void main(String[] args) {
        String frase = Utils.llegirfraseString("String");
        char lletra = Utils.llegirChar("caracter");
        int cops = 0;

        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == lletra) {
                cops++;
            }
        }

        if (cops == 0) {
            System.out.println("la lletra" + " " + lletra + " " + "no surt cap cop a la paraula" + " " + frase);
        } else {
            System.out.println("la lletra" + " " + lletra + " " + "surt" + " " + cops + " " + "cops a la parauala" + " " + frase);
        }

        Utils.borrarPantalla();
    }
}
