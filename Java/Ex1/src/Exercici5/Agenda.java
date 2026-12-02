package Exercici5;

import java.util.ArrayList;

class Agenda {
    private ArrayList<Contacte> contactes = new ArrayList<>();

    public void afegirContacte(Contacte c) {
        contactes.add(c);
    }

    public Contacte buscarContacte(String nom, String cognoms) {
        for (Contacte c : contactes) {
            if (c.getNom().equalsIgnoreCase(nom) && c.getCognoms().equalsIgnoreCase(cognoms)) {
                return c;
            }
        }
        return null;
    }

    public void mostrarTots() {
        if (contactes.isEmpty()) {
            System.out.println("L'agenda està buida.");
        } else {
            for (Contacte c : contactes) {
                System.out.println(c);
            }
        }
    }
}
