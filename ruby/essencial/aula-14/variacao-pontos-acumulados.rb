# Some o número de cada rodada ao total anterior em 4 etapas. Resultado esperado: 1, 3, 6, 10.
# O acumulador começa em zero e guarda a soma das rodadas.
n = 4
total = 0
(1..n).each do |i|
  total += i
  puts total
end

# Aula 14 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
