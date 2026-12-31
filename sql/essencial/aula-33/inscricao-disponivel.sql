-- Exemplo: com 14 anos e 3 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
-- AND combina os dois requisitos antes de CASE escolher a mensagem.
SELECT CASE WHEN 14 >= 12 AND 3 > 0
    THEN 'Sim' ELSE 'Não' END AS inscricao;

-- Aula 33 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
