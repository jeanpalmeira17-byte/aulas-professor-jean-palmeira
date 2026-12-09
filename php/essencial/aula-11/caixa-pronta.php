<?php
// Exercício: uma caixa só pode sair quando está lacrada e etiquetada.
$lacrada = false;
$etiquetada = true;
// Solução: combine os requisitos com o operador lógico E. Se um for falso, a saída fica pendente.
$pronta = $lacrada && $etiquetada;
echo 'Caixa pronta: ';
var_export($pronta);
echo PHP_EOL;

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
