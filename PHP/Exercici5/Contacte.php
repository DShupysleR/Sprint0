<?php

class Contacte
{
    private string $nom;
    private string $cognoms;
    private string $telefon;
    private string $email;

    public function __construct(string $nom, string $cognoms, string $telefon, string $email)
    {
        $this->nom = $nom;
        $this->cognoms = $cognoms;
        $this->telefon = $telefon;
        $this->email = $email;
    }

    public function getNom(): string
    {
        return $this->nom;
    }

    public function getCognoms(): string
    {
        return $this->cognoms;
    }

    public function getTelefon(): string
    {
        return $this->telefon;
    }

    public function getEmail(): string
    {
        return $this->email;
    }

    public function __toString(): string
    {
        return $this->nom . " " . $this->cognoms . " | Tel: " . $this->telefon . " | Email: " . $this->email;
    }
}