-- Em SQLite, % devolve o resto da divisão entre inteiros.
WITH lote(fichas, tamanho) AS (
    SELECT 26, 4
)
SELECT fichas % tamanho AS avulsas FROM lote;

-- Aula 31 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/12/2026
