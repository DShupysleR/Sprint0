<?php

$temperatures = [17, 19, 18, 21, 20, 17, 19, 20, 21, 24, 26, 25, 20, 18, 19, 17, 22, 20, 25, 28, 25];

$max = $temperatures[0];
$min = $temperatures[0];
$suma = 0;
$diesMesDe20 = 0;

foreach ($temperatures as $t) {
    if ($t > $max) {
        $max = $t;
    }
    if ($t < $min) {
        $min = $t;
    }
    if ($t > 20) {
        $diesMesDe20++;
    }
    $suma += $t;
}

$mitjana = $suma / count($temperatures);

echo "Temperatura màxima = $max" . PHP_EOL;
echo "Temperatura mínima = $min" . PHP_EOL;
echo "Temperatura mitjana = $mitjana" . PHP_EOL;
echo "Dies amb més de 20 graus = $diesMesDe20" . PHP_EOL;