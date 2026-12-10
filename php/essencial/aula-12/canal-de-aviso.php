<?php
// O aviso pode ser enviado por e-mail ou SMS. Basta um canal disponível.
$email = false;
$sms = true;
$podeEnviar = $email || $sms;
echo 'Pode enviar: ';
var_export($podeEnviar);
echo PHP_EOL;

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
