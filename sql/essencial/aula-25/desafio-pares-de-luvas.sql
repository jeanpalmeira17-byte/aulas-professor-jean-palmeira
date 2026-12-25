-- Desafio: Mostre o total de luvas a cada novo par em 5 etapas. Resultado esperado: 2, 4, 6, 8, 10.
-- A consulta calcula um valor para cada linha e ordena por etapa.
WITH etapas(i) AS (
    SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5
)
SELECT i, i * 2 AS valor FROM etapas ORDER BY i;

-- Aula 25 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
