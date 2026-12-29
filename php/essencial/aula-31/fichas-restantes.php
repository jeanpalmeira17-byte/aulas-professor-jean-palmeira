<?php
// Ao formar grupos de 4 com 26 fichas, sobram 2. O operador % calcula esse resto.
function sobra($fichas, $tamanho) {
    return $fichas % $tamanho;
}

echo sobra(26, 4), PHP_EOL;

// Aula 31 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/12/2026
