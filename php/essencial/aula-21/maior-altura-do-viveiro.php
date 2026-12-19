<?php
$alturas = [18, 25, 21];
$maior = $alturas[0];
// Compare cada altura com a maior encontrada até agora.
foreach ($alturas as $altura) {
    if ($altura > $maior) {
        $maior = $altura;
    }
}
echo $maior, PHP_EOL;

// Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
