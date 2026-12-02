<?php

echo "Introdueix un número: ";
$n = (int) trim(fgets(STDIN));
//$n = (int) readline("Introdueix un número: ");

if ($n > 0) {
    for ($i = 1; $i <= $n; $i++) {
        echo $i . " ";
    }
} elseif ($n < 0) {
    for ($i = $n; $i < 0; $i++) {
        echo $i . " ";
    }
}

echo PHP_EOL;
