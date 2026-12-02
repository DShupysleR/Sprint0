<?php

// Compta quantes vegades apareix cada lletra del text
function comptarLletres(string $text): array
{
    $comptador = [];
    $caracters = mb_str_split(mb_strtolower($text));

    foreach ($caracters as $c) {
        if (preg_match('/^\p{L}$/u', $c)) {
            if (isset($comptador[$c])) {
                $comptador[$c]++;
            } else {
                $comptador[$c] = 1;
            }
        }
    }

    return $comptador;
}

// Heterograma: cap lletra es repeteix
function esHeterograma(string $text): bool
{
    $comptador = comptarLletres($text);

    foreach ($comptador as $vegades) {
        if ($vegades > 1) {
            return false;
        }
    }

    return true;
}

// Isograma: totes les lletres apareixen el mateix nombre de cops
function esIsograma(string $text): bool
{
    $comptador = comptarLletres($text);
    $vegadesPrimera = -1;

    foreach ($comptador as $vegades) {
        if ($vegadesPrimera === -1) {
            $vegadesPrimera = $vegades;
        } elseif ($vegades !== $vegadesPrimera) {
            return false;
        }
    }

    return true;
}

$paraula = readline("Introdueix una paraula: ");

if (esHeterograma($paraula)) {
    echo "\"$paraula\" és un heterograma." . PHP_EOL;
} else {
    echo "\"$paraula\" NO és un heterograma." . PHP_EOL;
}

if (esIsograma($paraula)) {
    echo "\"$paraula\" és un isograma." . PHP_EOL;
} else {
    echo "\"$paraula\" NO és un isograma." . PHP_EOL;
}