<?php
// Exercício: verifique se há material para consulta quando o livro e a apostila estão indisponíveis.
$livroDisponivel = false;
$apostilaDisponivel = false;

// Solução: o OU lógico é falso quando as duas alternativas são falsas.
$podeConsultar = $livroDisponivel || $apostilaDisponivel;
echo 'Material disponível: ';
var_export($podeConsultar);
echo PHP_EOL;

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
