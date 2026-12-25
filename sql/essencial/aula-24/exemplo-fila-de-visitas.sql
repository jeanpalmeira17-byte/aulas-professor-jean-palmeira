-- Numere as visitas a partir de 1 em 3 etapas. Resultado esperado: 1, 2, 3.
-- A consulta calcula um valor para cada linha e ordena por etapa.
WITH etapas(i) AS (
    SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3
)
SELECT i, i AS valor FROM etapas ORDER BY i;

-- Aula 24 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
