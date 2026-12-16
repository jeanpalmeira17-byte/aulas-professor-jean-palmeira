<?php
// A caixa vazia contribui com zero. Percorra as quantidades e some cada uma ao total.
$total = 0;
foreach ([2, 0, 5] as $quantidade) {
    $total += $quantidade;
}
echo $total, PHP_EOL;
// Aula 18 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
