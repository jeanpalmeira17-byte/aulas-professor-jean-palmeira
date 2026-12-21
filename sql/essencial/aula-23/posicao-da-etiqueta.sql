-- MIN encontra a primeira posição correspondente; COALESCE retorna -1 se não existir.
WITH etiquetas(posicao, codigo) AS (
    SELECT 0, 101 UNION ALL SELECT 1, 103 UNION ALL SELECT 2, 109
)
SELECT COALESCE(MIN(posicao), -1) AS posicao FROM etiquetas WHERE codigo = 103;

-- Aula 23 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
