<?php
// Compare 8 lápis contados com 8 esperados. Como as quantidades coincidem, a comparação de diferença dá falso.
$contados = 8;
$esperados = 8;
echo 'Há diferença: ';
var_export($contados !== $esperados);
echo PHP_EOL;

// Aula 15 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
