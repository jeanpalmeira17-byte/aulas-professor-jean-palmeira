<?php
// Desafio: procure o código 109 no catálogo. A solução deve indicar que ele existe.
$codigos = [101, 103, 109];
$encontrado = false;
// O booleano registra se encontramos o código procurado.
foreach ($codigos as $codigo) {
    if ($codigo === 109) {
        $encontrado = true;
    }
}
var_export($encontrado);
echo PHP_EOL;

// Aula 22 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 20/12/2026
