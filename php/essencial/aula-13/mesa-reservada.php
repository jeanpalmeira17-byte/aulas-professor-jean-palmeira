<?php
$reservada = true;
// A mesa está reservada. Negar verdadeiro produz falso, então a mesa não está disponível.
$disponivel = !$reservada;
echo 'Mesa disponível: ';
var_export($disponivel);
echo PHP_EOL;

// Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 11/12/2026
