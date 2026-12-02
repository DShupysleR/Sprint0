<?php

echo "Introdueix una contrasenya: ";
$pass = trim(fgets(STDIN));

//$pass = readline("Introdueix una contrasenya: ");

$longitudOk = mb_strlen($pass) >= 8;
$teMajuscula = false;
$teNumero = false;

for ($i = 0; $i < mb_strlen($pass); $i++) {
    $c = mb_substr($pass, $i, 1);

    if ($c !== mb_strtolower($c)) {
        $teMajuscula = true;
    }
    if (ctype_digit($c)) {
        $teNumero = true;
    }
}

if ($longitudOk && $teMajuscula && $teNumero) {
    echo "La contrasenya és correcta." . PHP_EOL;
} else {
    echo "La contrasenya NO és correcta. No compleix:" . PHP_EOL;

    if (!$longitudOk) {
        echo "- Ha de tenir almenys 8 caràcters." . PHP_EOL;
    }
    if (!$teMajuscula) {
        echo "- Ha de contenir una majúscula." . PHP_EOL;
    }
    if (!$teNumero) {
        echo "- Ha de contenir un número." . PHP_EOL;
    }
}
