<?php
// Ao formar grupos de 5 com 38 fichas, sobram 3. O operador % calcula esse resto.
function sobra($fichas, $tamanho) {
    return $fichas % $tamanho;
}

echo sobra(38, 5), PHP_EOL;

// Aula 31 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/12/2026
