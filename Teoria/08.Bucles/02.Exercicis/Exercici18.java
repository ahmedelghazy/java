//Calcular per n alumnes la nota final de M3 (caldrà demanar a l'usuari quants alumnes). A cada alumne se li pregunta la nota de cada UF.
//Nota final = (notaUF1 * 0,4) + (notaUF2 * 0,35) + (notaUF3 * 0,25)
//A més cal indicar quants alumnes han superat alguna UF amb nota més gran que 8 i quants amb nota més gran que 5 i més petita que 6 (5-6).
public class Exercici18 {
    public static void main(String[] args) {
        int alumnes = Utils.llegirEnter("introdueix numero dalumenes");
        int nota_UF = 0;
        int nota_UF2 = 0;
        int nota_UF3 = 0;

        for (int i = 1 ; i <=alumnes; i++) {
            System.out.println(nota_UF = Utils.llegirEnter("Uf"));
            System.out.println(nota_UF2 = Utils.llegirEnter("Uf2"));
            System.out.println(nota_UF3 = Utils.llegirEnter("Uf3"));

            double nota_final = Math.round((nota_UF * 0.4) + (nota_UF2 * 0.35) + (nota_UF3 * 0.25));

            System.out.printf("nota final:" + nota_final);
            alumnes--;

            int mes8 = 0;
            int mes5_6 = 0;
            if (nota_UF > 8 || nota_UF2 > 8 || nota_UF3 > 8) {
                mes8++;
            } else if (nota_UF > 5 || nota_UF2 > 5 || nota_UF3 > 5 && nota_UF > 6 || nota_UF2 > 6 || nota_UF3 > 6) {
                mes5_6++;

            }
            System.out.println("alumens amb uf de mes de 8" + mes8);
            System.out.println("alumees nota entre 5 i 6" + mes5_6);

        }
    }
}
