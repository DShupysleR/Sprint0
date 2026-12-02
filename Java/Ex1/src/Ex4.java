/*
Exercici 4

En aquest programa farem 2 funcions. Cadascuna d'aquestes funcions tindrà com a paràmetre un string.

    » La primera funció detectarà si un string és un heterograma (cap lletra es repeteix) com per exemple "residu" o "brou".
    » La segona funció detectarà si un string és un isograma, és a dir, que en una mateixa paraula les lletres que apareixen, ho fan el mateix nombre de cops. Per exemple: "mama" o "papa".
 */
import java.util.HashMap;
import java.util.Scanner;

public class Ex4 {

    public static HashMap<Character, Integer> comptarLletres(String text) {
        HashMap<Character, Integer> comptador = new HashMap<>();

        for (int i = 0; i < text.length(); i++) {
            char c = Character.toLowerCase(text.charAt(i));

            if (Character.isLetter(c)) {
                if (comptador.containsKey(c)) {
                    comptador.put(c, comptador.get(c) + 1);
                } else {
                    comptador.put(c, 1);
                }
            }
        }

        return comptador;
    }

    // mètode per trobar un Heterograma (cap lletra es repeteix)
    public static boolean esHeterograma(String text) {
        HashMap<Character, Integer> comptador = comptarLletres(text);

        for (int vegades : comptador.values()) {
            if (vegades > 1) {
                return false;
            }
        }

        return true;
    }

    // mètode per trobar un Isograma (totes les lletres apareixen el mateix nombre de cops)
    public static boolean esIsograma(String text) {
        HashMap<Character, Integer> comptador = comptarLletres(text);

        int vegadesPrimera = -1; // Comencem fora de l'index del HashMap (que es com un array), si no la caguem

        for (int vegades : comptador.values()) {
            if (vegadesPrimera == -1) {
                vegadesPrimera = vegades;
            } else if (vegades != vegadesPrimera) {
                return false;
            }
        }

        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introdueix una paraula: ");
        String paraula = sc.nextLine();

        if (esHeterograma(paraula)) {
            System.out.println("\"" + paraula + "\" és un heterograma.");
        } else {
            System.out.println("\"" + paraula + "\" NO és un heterograma.");
        }

        if (esIsograma(paraula)) {
            System.out.println("\"" + paraula + "\" és un isograma.");
        } else {
            System.out.println("\"" + paraula + "\" NO és un isograma.");
        }

        sc.close();
    }
}