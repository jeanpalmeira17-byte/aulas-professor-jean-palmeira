-- Desafio: Some o número de cada rodada ao total anterior em 5 etapas. Resultado esperado: 1, 3, 6, 10, 15.
-- SUM com OVER acumula os valores na ordem das etapas.
WITH etapas(i) AS (
    SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5
)
SELECT i, SUM(i) OVER (ORDER BY i) AS valor FROM etapas ORDER BY i;

-- Aula 27 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
