<?php
// Cada acerto vale três pontos nesta partida.
function pontuar($acertos, $valor) {
    return $acertos * $valor;
}

echo pontuar(4, 3), PHP_EOL;

// Aula 29 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 27/12/2026
