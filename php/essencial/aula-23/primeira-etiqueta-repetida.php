<?php
$codigos = [103, 103, 109];
$posicao = -1;
// foreach fornece a posição e o valor de cada elemento.
foreach ($codigos as $indice => $codigo) {
    if ($codigo === 103) {
        $posicao = $indice;
        break;
    }
}
echo $posicao, PHP_EOL;

// Aula 23 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
