<?php
// Exemplo: com 14 anos e 3 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
function podeInscrever($idade, $vagas) {
    return $idade >= 12 && $vagas > 0;
}

var_export(podeInscrever(14, 3));
echo PHP_EOL;

// Aula 33 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
