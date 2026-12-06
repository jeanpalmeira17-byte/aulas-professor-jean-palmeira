<?php
$estoque = 6;
$minimo = 6;
// Quando há exatamente 6 cadernos, >= é verdadeiro porque inclui a igualdade.
$suficiente = $estoque >= $minimo;
echo 'Estoque suficiente: ';
var_export($suficiente);
echo PHP_EOL;

// Aula 8 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 06/12/2026
