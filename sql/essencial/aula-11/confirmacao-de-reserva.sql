-- No SQLite, AND exige as duas condições. O resultado 1 representa verdadeiro.
WITH requisitos AS (SELECT 1 AS sala_livre, 1 AS horario_confirmado)
SELECT sala_livre AND horario_confirmado AS reserva_pronta
FROM requisitos;

-- Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
