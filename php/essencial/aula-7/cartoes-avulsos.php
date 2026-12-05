<?php
// Exercício: agrupe 29 cartões em envelopes de 6 e descubra quantos sobram.
$cartoes = 29;
$porEnvelope = 6;
// Solução: use % para calcular o resto da divisão, que é 5.
$avulsos = $cartoes % $porEnvelope;
echo "Cartões avulsos: $avulsos" . PHP_EOL;

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 05/12/2026
