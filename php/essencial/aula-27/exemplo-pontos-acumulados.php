<?php
// Some o número de cada rodada ao total anterior em 3 etapas. Resultado esperado: 1, 3, 6.
// O acumulador começa em zero e guarda a soma das rodadas.
$total = 0;
for ($i = 1; $i <= 3; $i++) {
    $total += $i;
    echo $total, PHP_EOL;
}

// Aula 27 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
