<?php
$retirada = true;
$entrega = true;

// O OU lógico também é verdadeiro quando as duas opções estão disponíveis.
$disponivel = $retirada || $entrega;
echo 'Há uma opção disponível: ';
var_export($disponivel);
echo PHP_EOL;

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
