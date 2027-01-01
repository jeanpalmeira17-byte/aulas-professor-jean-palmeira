<?php
// Variação: com convite 0 e ingresso 1, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: sim.
function podeEntrar($convite, $ingresso) {
    return $convite === 1 || $ingresso === 1;
}

var_export(podeEntrar(0, 1));
echo PHP_EOL;

// Aula 34 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
