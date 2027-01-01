<?php
// Exemplo: com convite 1 e ingresso 0, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: sim.
function podeEntrar($convite, $ingresso) {
    return $convite === 1 || $ingresso === 1;
}

var_export(podeEntrar(1, 0));
echo PHP_EOL;

// Aula 34 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
