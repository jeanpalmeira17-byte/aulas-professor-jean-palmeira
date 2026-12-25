# Desafio: Some o número de cada rodada ao total anterior em 5 etapas. Resultado esperado: 1, 3, 6, 10, 15.
# Solução: O acumulador começa em zero e guarda a soma das rodadas.
total = 0
for i in range(1, 6):
    total += i
    print(total)

# Aula 27 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
