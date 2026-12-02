<?php

class Agenda
{
    private array $contactes = [];

    public function afegirContacte(Contacte $c): void
    {
        $this->contactes[] = $c;
    }

    public function buscarContacte(string $nom, string $cognoms): ?Contacte
    {
        foreach ($this->contactes as $c) {
            if (
                mb_strtolower($c->getNom()) === mb_strtolower($nom) &&
                mb_strtolower($c->getCognoms()) === mb_strtolower($cognoms)
            ) {
                return $c;
            }
        }
        return null;
    }

    public function mostrarTots(): void
    {
        if (empty($this->contactes)) {
            echo "L'agenda està buida." . PHP_EOL;
        } else {
            foreach ($this->contactes as $c) {
                echo $c . PHP_EOL;
            }
        }
    }
}