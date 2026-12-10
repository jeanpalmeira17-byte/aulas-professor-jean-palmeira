# Exercício: verifique se há material para consulta quando o livro e a apostila estão indisponíveis.
livro_disponivel = False
apostila_disponivel = False

# Solução: o OU lógico é falso quando as duas alternativas são falsas.
pode_consultar = livro_disponivel or apostila_disponivel
print("Material disponível:", pode_consultar)

# Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
