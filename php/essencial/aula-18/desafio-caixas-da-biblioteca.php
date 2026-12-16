<?php
// Desafio: some 4, 1 e 6 cadernos. A solução soma as três quantidades e mostra 11.
// Percorra as quantidades e some cada uma ao total.
$total = 0;
foreach ([4, 1, 6] as $quantidade) {
    $total += $quantidade;
}
echo $total, PHP_EOL;
// Aula 18 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
