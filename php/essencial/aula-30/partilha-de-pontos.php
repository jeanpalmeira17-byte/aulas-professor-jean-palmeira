<?php
// Divida 24 pontos entre 4 jogadores. Cada jogador recebe 6 pontos.
function repartir($pontos, $jogadores) {
    return intdiv($pontos, $jogadores);
}

echo repartir(24, 4), PHP_EOL;

// Aula 30 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/12/2026
