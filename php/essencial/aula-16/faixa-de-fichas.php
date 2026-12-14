<?php
$fichas = 5;
$minimo = 3;
$maximo = 7;

// Para ficar na faixa de 3 a 7, o valor precisa atender aos dois limites, incluindo as pontas.
$naFaixa = $fichas >= $minimo && $fichas <= $maximo;
var_export($naFaixa);
echo PHP_EOL;

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
