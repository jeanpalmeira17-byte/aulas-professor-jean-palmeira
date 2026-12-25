# Conte de trás para frente até 1 em 3 etapas. Resultado esperado: 3, 2, 1.
# Subtraia o índice do limite e acrescente 1 para incluir o último passo.
n = 3
(1..n).each do |i|
  puts n - i + 1
end

# Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
