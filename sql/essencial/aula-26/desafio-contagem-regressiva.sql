-- Desafio: Conte de trás para frente até 1 em 5 etapas. Resultado esperado: 5, 4, 3, 2, 1.
-- A consulta calcula um valor para cada linha e ordena por etapa.
WITH etapas(i) AS (
    SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5
)
SELECT i, 5 - i + 1 AS valor FROM etapas ORDER BY i;

-- Aula 26 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
