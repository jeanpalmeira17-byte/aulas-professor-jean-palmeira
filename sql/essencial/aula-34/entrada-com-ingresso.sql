-- Variação: com convite 0 e ingresso 1, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: sim.
-- OR aceita qualquer uma das credenciais antes de CASE escolher a mensagem.
SELECT CASE WHEN 0 = 1 OR 1 = 1
    THEN 'Sim' ELSE 'Não' END AS entrada;

-- Aula 34 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
