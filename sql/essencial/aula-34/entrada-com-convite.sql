-- Exemplo: com convite 1 e ingresso 0, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: sim.
-- OR aceita qualquer uma das credenciais antes de CASE escolher a mensagem.
SELECT CASE WHEN 1 = 1 OR 0 = 1
    THEN 'Sim' ELSE 'Não' END AS entrada;

-- Aula 34 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
