-- MAX retorna o maior valor da coluna.
WITH mudas(altura) AS (
    SELECT 18 UNION ALL SELECT 25 UNION ALL SELECT 21
)
SELECT MAX(altura) AS maior_altura FROM mudas;

-- Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
