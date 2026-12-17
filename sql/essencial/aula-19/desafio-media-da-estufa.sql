-- Desafio: encontre a média de 17, 21 e 28 graus. A solução soma 66 e divide por 3 para obter 22.
-- AVG calcula a média dos valores da coluna.
WITH leituras(valor) AS (
    SELECT 17 UNION ALL SELECT 21 UNION ALL SELECT 28
)
SELECT AVG(valor * 1.0) AS media FROM leituras;

-- Aula 19 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 17/12/2026
