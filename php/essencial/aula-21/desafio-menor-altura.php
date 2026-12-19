<?php
// Desafio: encontre a menor altura entre 19, 13 e 22 cm. A solução deve mostrar 13.
$alturas = [19, 13, 22];
$menor = $alturas[0];
// Compare cada altura com a menor encontrada até agora.
foreach ($alturas as $altura) {
    if ($altura < $menor) {
        $menor = $altura;
    }
}
echo $menor, PHP_EOL;

// Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
