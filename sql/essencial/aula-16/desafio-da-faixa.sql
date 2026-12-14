-- Exercício: verifique se 8 fichas cabem na faixa de 3 a 7. Solução: confira os dois limites. O limite superior falha.
-- No SQLite, BETWEEN inclui os extremos. A consulta retorna 0.
SELECT 8 BETWEEN 3 AND 7 AS dentro_da_faixa;

-- Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
