<?php
$alturas = [15, 20, 25];
$quantidade = 0;
// Conte as mudas com pelo menos 20 cm.
foreach ($alturas as $altura) {
    if ($altura >= 20) {
        $quantidade++;
    }
}
echo $quantidade, PHP_EOL;

// Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
