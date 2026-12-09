<?php
$projetorDisponivel = true;
$caboConectado = false;

// O projetor está disponível, mas falta o cabo. Com apenas uma condição verdadeira, o resultado é falso.
$pronto = $projetorDisponivel && $caboConectado;
echo 'Equipamento pronto: ';
var_export($pronto);
echo PHP_EOL;

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
