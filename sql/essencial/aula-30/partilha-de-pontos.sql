-- A divisão usa o número de jogadores da equipe como divisor.
WITH equipe(pontos, jogadores) AS (
    SELECT 24, 4
)
SELECT pontos / jogadores AS pontos_por_jogador FROM equipe;

-- Aula 30 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/12/2026
