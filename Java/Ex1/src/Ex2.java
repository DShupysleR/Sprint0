/* Exercici 2

Determinar si una contrasenya:

    » Té almenys 8 caràcters.
    » Conté una majúscula.
    » Conté un número.

Al finalitzar mostrar si la contrasenya és correcte o si no ho és, mostrar quines condicions no compleix.
 */
import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introdueix una contrasenya: ");
        String pass = sc.nextLine();

        boolean longitudOk = pass.length() >= 8;
        boolean teMajuscula = false;
        boolean teNumero = false;

        for (int i = 0; i < pass.length(); i++) {
            char c = pass.charAt(i);

            if (Character.isUpperCase(c)) {
                teMajuscula = true;
            }
            if (Character.isDigit(c)) {
                teNumero = true;
            }
        }

        if (longitudOk && teMajuscula && teNumero) {
            System.out.println("La contrasenya és correcta.");
        } else {
            System.out.println("La contrasenya NO és correcta. No compleix:");

            if (!longitudOk) {
                System.out.println("- Ha de tenir almenys 8 caràcters.");
            }
            if (!teMajuscula) {
                System.out.println("- Ha de contenir una majúscula.");
            }
            if (!teNumero) {
                System.out.println("- Ha de contenir un número.");
            }
        }

        sc.close();
    }
}