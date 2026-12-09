<?php
$salaLivre = true;
$horarioConfirmado = true;

// && combina as duas condições. var_export mostra true ou false.
$reservaPronta = $salaLivre && $horarioConfirmado;
echo 'Reserva pronta: ';
var_export($reservaPronta);
echo PHP_EOL;

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
