# Desafio: conte as mudas de 12, 25 e 31 cm com altura de pelo menos 25 cm. A solução deve mostrar 2.
# Conte somente as mudas que atingem 25 cm.
alturas = [12, 25, 31]
quantidade = 0
for altura in alturas:
    if altura >= 25:
        quantidade += 1
print(quantidade)

# Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
