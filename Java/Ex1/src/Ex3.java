/* Donat un array de temperatures, digues:

    » Temperatura màxima.
    » Temperatura mínima.
    » Temperatura mitjana.
    » Dies amb més de 20 graus.

    Exemple: [17, 19, 18, 21, 20, 17, 19, 20, 21, 24, 26, 25, 20, 18, 19, 17, 22, 20, 25, 28, 25]

        » Temperatura màxima = 28.
        » Temperatura mínima = 17.
        » Temperatura mitjana = 21.
        » Dies amb més de 20 graus = 9.

*/
public class Ex3 {
    public static void main(String[] args) {
        int[] temperatures = {17, 19, 18, 21, 20, 17, 19, 20, 21, 24, 26, 25, 20, 18, 19, 17, 22, 20, 25, 28, 25};

        int max = temperatures[0];
        int min = temperatures[0];
        int suma = 0;
        int diesMesDe20 = 0;

        for (int i = 0; i < temperatures.length; i++) {
            int t = temperatures[i];

            if (t > max) {
                max = t;
            }
            if (t < min) {
                min = t;
            }
            if (t > 20) {
                diesMesDe20++;
            }
            suma += t;
        }

        double mitjana = (double) suma / temperatures.length;

        System.out.println("Temperatura màxima = " + max);
        System.out.println("Temperatura mínima = " + min);
        System.out.println("Temperatura mitjana = " + mitjana);
        System.out.println("Dies amb més de 20 graus = " + diesMesDe20);
    }
}