-- Desafio: calcule o placar de cada equipe. A solução agrupa por nome.
-- GROUP BY reúne as rodadas da mesma equipe antes de somar os pontos.
WITH rodadas(equipe, pontos) AS (
    SELECT 'Verde', 9 UNION ALL SELECT 'Verde', 4 UNION ALL SELECT 'Azul', 9 UNION ALL SELECT 'Azul', 3
)
SELECT equipe, SUM(pontos) AS total
FROM rodadas
GROUP BY equipe
ORDER BY equipe;

-- Aula 28 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 26/12/2026
