package Exercici5;/*
Exercici 5

Mitjançant programació orientada a objectes, tracta de crear una agenda de contactes. Cada contacte tindrà:

    » Nom
    » Cognoms
    » Nº telèfon
    » Email

A l'agenda podrem afegir contactes nous, veure un contacte introduint nom i cognoms, i veure tots els contactes enregistrats.
 */

import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = new Agenda();
        int opcio;

        do {
            System.out.println();
            System.out.println("--- AGENDA ---");
            System.out.println("1. Afegir contacte");
            System.out.println("2. Veure un contacte");
            System.out.println("3. Veure tots els contactes");
            System.out.println("0. Sortir");
            System.out.print("Tria una opció: ");
            opcio = sc.nextInt();
            sc.nextLine();

            switch (opcio) {
                case 1:
                    System.out.print("Nom: ");
                    String nom = sc.nextLine();
                    System.out.print("Cognoms: ");
                    String cognoms = sc.nextLine();
                    System.out.print("Telèfon: ");
                    String telefon = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    agenda.afegirContacte(new Contacte(nom, cognoms, telefon, email));
                    System.out.println("Contacte afegit.");
                    break;

                case 2:
                    System.out.print("Nom: ");
                    String nomBuscat = sc.nextLine();
                    System.out.print("Cognoms: ");
                    String cognomsBuscats = sc.nextLine();

                    Contacte trobat = agenda.buscarContacte(nomBuscat, cognomsBuscats);
                    if (trobat != null) {
                        System.out.println(trobat);
                    } else {
                        System.out.println("No s'ha trobat el contacte.");
                    }
                    break;

                case 3:
                    agenda.mostrarTots();
                    break;

                case 0:
                    System.out.println("Adéu!");
                    break;

                default:
                    System.out.println("Opció no vàlida.");
            }
        } while (opcio != 0);

        sc.close();
    }
}