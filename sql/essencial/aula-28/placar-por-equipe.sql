-- GROUP BY reúne as rodadas da mesma equipe antes de somar os pontos.
WITH rodadas(equipe, pontos) AS (
    SELECT 'Azul', 7 UNION ALL SELECT 'Azul', 5 UNION ALL SELECT 'Verde', 9
)
SELECT equipe, SUM(pontos) AS total
FROM rodadas
GROUP BY equipe
ORDER BY equipe;

-- Aula 28 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 26/12/2026
