<?php
// Variação: com 12 anos e 0 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
function podeInscrever($idade, $vagas) {
    return $idade >= 12 && $vagas > 0;
}

var_export(podeInscrever(12, 0));
echo PHP_EOL;

// Aula 33 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
