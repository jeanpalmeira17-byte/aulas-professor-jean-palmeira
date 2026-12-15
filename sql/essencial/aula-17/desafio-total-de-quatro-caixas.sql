-- Desafio: acrescente uma caixa rosa e conte quatro caixas. A solução adiciona uma linha antes de usar COUNT(*).
WITH caixas(cor) AS (
    SELECT 'azul' UNION ALL SELECT 'verde' UNION ALL SELECT 'azul' UNION ALL SELECT 'rosa'
)
SELECT COUNT(*) AS total FROM caixas;
-- Aula 17 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 15/12/2026
