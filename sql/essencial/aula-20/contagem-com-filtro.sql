-- WHERE seleciona as linhas antes de COUNT contar as restantes.
WITH mudas(altura) AS (
    SELECT 15 UNION ALL SELECT 20 UNION ALL SELECT 25
)
SELECT COUNT(*) AS quantidade FROM mudas WHERE altura >= 20;

-- Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
