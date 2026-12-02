/*Exercici 1

L'usuari introdueix un número, si el número és positiu, el programa escriu tots els nombres de 0 a aquest nombre positiu, d'un en un. Si el número és negatiu, el programa escriu tots els nombres des d'aquest nombre negatiu fins a 0. També d'un en un.

    Exemple:

    Si entra "3" el programa ha de tornar "1 2 3"

    Si entra "-4" el programa ha de tornar "-4 -3 -2 -1"
*/
import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);

        System.out.print("Introdueix un número: ");
        int n = num.nextInt();

        if (n > 0) {
            for (int i = 1; i <= n; i++) {
                System.out.print(i + " ");
            }
        } else if (n < 0) {
            for (int i = n; i < 0; i++) {
                System.out.print(i + " ");
            }
        }

        num.close();
    }
}