-- AVG calcula a média dos valores da coluna.
WITH leituras(valor) AS (
    SELECT 18 UNION ALL SELECT 21 UNION ALL SELECT 25
)
SELECT AVG(valor * 1.0) AS media FROM leituras;

-- Aula 19 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 17/12/2026
