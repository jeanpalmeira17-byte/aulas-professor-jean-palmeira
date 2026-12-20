-- EXISTS indica se há pelo menos uma linha correspondente.
WITH etiquetas(codigo) AS (
    SELECT 101 UNION ALL SELECT 103 UNION ALL SELECT 109
)
SELECT CASE WHEN EXISTS (SELECT 1 FROM etiquetas WHERE codigo = 103)
    THEN 1 ELSE 0 END AS encontrado;

-- Aula 22 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 20/12/2026
