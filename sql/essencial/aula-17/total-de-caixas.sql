-- COUNT(*) conta as linhas da tabela temporária da consulta.
WITH caixas(numero) AS (
    SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3
)
SELECT COUNT(*) AS total FROM caixas;
-- Aula 17 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 15/12/2026
