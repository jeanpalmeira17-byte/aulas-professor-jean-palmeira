<?php
// Divida 35 pontos entre 5 jogadores. Cada jogador recebe 7 pontos.
function repartir($pontos, $jogadores) {
    return intdiv($pontos, $jogadores);
}

echo repartir(35, 5), PHP_EOL;

// Aula 30 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/12/2026
