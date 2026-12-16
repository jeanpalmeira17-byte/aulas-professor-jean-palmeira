-- Desafio: some 4, 1 e 6 cadernos. A solução soma as três quantidades e mostra 11.
-- SUM soma os valores da coluna quantidade.
WITH caixas(quantidade) AS (
    SELECT 4 UNION ALL SELECT 1 UNION ALL SELECT 6
)
SELECT SUM(quantidade) AS total FROM caixas;
-- Aula 18 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
