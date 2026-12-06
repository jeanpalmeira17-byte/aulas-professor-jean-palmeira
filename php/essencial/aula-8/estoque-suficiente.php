<?php
$estoque = 8;
$minimo = 6;

// Compare as quantidades. var_export mostra o booleano true ou false.
$suficiente = $estoque >= $minimo;
echo "Estoque suficiente: ";
var_export($suficiente);
echo PHP_EOL;

// Aula 8 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 06/12/2026
