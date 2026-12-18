<?php
// Desafio: conte as mudas de 12, 25 e 31 cm com altura de pelo menos 25 cm. A solução deve mostrar 2.
$alturas = [12, 25, 31];
$quantidade = 0;
// Conte as mudas com pelo menos 25 cm.
foreach ($alturas as $altura) {
    if ($altura >= 25) {
        $quantidade++;
    }
}
echo $quantidade, PHP_EOL;

// Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
