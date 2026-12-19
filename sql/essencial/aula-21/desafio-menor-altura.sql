-- Desafio: encontre a menor altura entre 19, 13 e 22 cm. A solução deve mostrar 13.
-- MIN retorna o menor valor da coluna.
WITH mudas(altura) AS (
    SELECT 19 UNION ALL SELECT 13 UNION ALL SELECT 22
)
SELECT MIN(altura) AS menor_altura FROM mudas;

-- Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
