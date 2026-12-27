-- A expressão calcula a pontuação de cada partida antes da soma.
WITH partidas(equipe, acertos, valor) AS (
    SELECT 'Azul', 4, 3 UNION ALL SELECT 'Verde', 2, 5
)
SELECT equipe, SUM(acertos * valor) AS pontos
FROM partidas
GROUP BY equipe;

-- Aula 29 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 27/12/2026
