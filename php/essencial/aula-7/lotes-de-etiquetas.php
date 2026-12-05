<?php
$etiquetas = 23;
$porLote = 5;
// intdiv retorna o quociente inteiro. % retorna o resto.
$completos = intdiv($etiquetas, $porLote);
$sobras = $etiquetas % $porLote;
echo "Lotes completos: $completos" . PHP_EOL;
echo "Etiquetas avulsas: $sobras" . PHP_EOL;

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 05/12/2026
