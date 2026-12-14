<?php
$fichas = 7;
$minimo = 3;
$maximo = 7;

// O máximo faz parte da faixa: 7 atende a 3 ≤ fichas ≤ 7.
$dentro = $fichas >= $minimo && $fichas <= $maximo;
echo 'Dentro da faixa: ';
var_export($dentro);
echo PHP_EOL;

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
