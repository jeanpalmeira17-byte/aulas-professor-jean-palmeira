-- COUNT(*) conta todas as linhas, inclusive quando uma cor se repete.
WITH caixas(cor) AS (
    SELECT 'azul' UNION ALL SELECT 'verde' UNION ALL SELECT 'azul'
)
SELECT COUNT(*) AS total FROM caixas;
-- Aula 17 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 15/12/2026
