-- SUM soma os valores da coluna quantidade.
WITH caixas(quantidade) AS (
    SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4
)
SELECT SUM(quantidade) AS total FROM caixas;
-- Aula 18 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
