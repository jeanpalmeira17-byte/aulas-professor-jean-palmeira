<?php
// Desafio: com 11 anos e 2 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
function podeInscrever($idade, $vagas) {
    return $idade >= 12 && $vagas > 0;
}

var_export(podeInscrever(11, 2));
echo PHP_EOL;

// Aula 33 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
