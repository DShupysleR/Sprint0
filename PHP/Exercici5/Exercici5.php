<?php

require_once 'Contacte.php';
require_once 'Agenda.php';

// Funció auxiliar per demanar una dada per teclat
function llegir(string $missatge): string
{
    echo $missatge;
    return trim(fgets(STDIN)); //Aquí si em funciona lol
}

$agenda = new Agenda();

do {
    echo PHP_EOL;
    echo "--- AGENDA ---" . PHP_EOL;
    echo "1. Afegir contacte" . PHP_EOL;
    echo "2. Veure un contacte" . PHP_EOL;
    echo "3. Veure tots els contactes" . PHP_EOL;
    echo "0. Sortir" . PHP_EOL;
    $opcio = (int) llegir("Tria una opció: ");

    switch ($opcio) {
        case 1:
            $nom = llegir("Nom: ");
            $cognoms = llegir("Cognoms: ");
            $telefon = llegir("Telèfon: ");
            $email = llegir("Email: ");

            $agenda->afegirContacte(new Contacte($nom, $cognoms, $telefon, $email));
            echo "Contacte afegit." . PHP_EOL;
            break;

        case 2:
            $nomBuscat = llegir("Nom: ");
            $cognomsBuscats = llegir("Cognoms: ");

            $trobat = $agenda->buscarContacte($nomBuscat, $cognomsBuscats);
            if ($trobat !== null) {
                echo $trobat . PHP_EOL;
            } else {
                echo "No s'ha trobat el contacte." . PHP_EOL;
            }
            break;

        case 3:
            $agenda->mostrarTots();
            break;

        case 0:
            echo "Adéu!" . PHP_EOL;
            break;

        default:
            echo "Opció no vàlida." . PHP_EOL;
    }
} while ($opcio !== 0);