-- Desafio: procure o código 110 na lista 103, 103 e 109. A solução mantém a posição -1, pois o código está ausente.
-- MIN encontra a primeira posição correspondente; COALESCE retorna -1 se não existir.
WITH etiquetas(posicao, codigo) AS (
    SELECT 0, 103 UNION ALL SELECT 1, 103 UNION ALL SELECT 2, 109
)
SELECT COALESCE(MIN(posicao), -1) AS posicao FROM etiquetas WHERE codigo = 110;

-- Aula 23 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
