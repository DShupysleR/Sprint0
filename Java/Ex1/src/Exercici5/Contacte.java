package Exercici5;

class Contacte {
    private String nom;
    private String cognoms;
    private String telefon;
    private String email;

    public Contacte(String nom, String cognoms, String telefon, String email) {
        this.nom = nom;
        this.cognoms = cognoms;
        this.telefon = telefon;
        this.email = email;
    }

    public String getNom() {
        return nom;
    }

    public String getCognoms() {
        return cognoms;
    }

    public String getTelefon() {
        return telefon;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return nom + " " + cognoms + " | Tel: " + telefon + " | Email: " + email;
    }
}