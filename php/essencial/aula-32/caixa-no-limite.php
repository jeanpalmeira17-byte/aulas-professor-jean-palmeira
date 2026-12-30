<?php
// Variação: 10 livros cabem em uma caixa para 10? Sim. O operador <= inclui a igualdade.
function cabe($livros, $limite) {
    return $livros <= $limite;
}

var_export(cabe(10, 10));
echo PHP_EOL;

// Aula 32 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/12/2026
