-- Desafio: conte as mudas de 12, 25 e 31 cm com altura de pelo menos 25 cm. A solução deve mostrar 2.
-- WHERE seleciona as linhas antes de COUNT contar as restantes.
WITH mudas(altura) AS (
    SELECT 12 UNION ALL SELECT 25 UNION ALL SELECT 31
)
SELECT COUNT(*) AS quantidade FROM mudas WHERE altura >= 25;

-- Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
