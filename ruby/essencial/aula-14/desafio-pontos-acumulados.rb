# Desafio: Some o número de cada rodada ao total anterior em 5 etapas. Resultado esperado: 1, 3, 6, 10, 15.
# O acumulador começa em zero e guarda a soma das rodadas.
n = 5
total = 0
(1..n).each do |i|
  total += i
  puts total
end

# Aula 14 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
