-- Desafio: Numere as visitas a partir de 1 em 5 etapas. Resultado esperado: 1, 2, 3, 4, 5.
-- A consulta calcula um valor para cada linha e ordena por etapa.
WITH etapas(i) AS (
    SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5
)
SELECT i, i AS valor FROM etapas ORDER BY i;

-- Aula 24 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
