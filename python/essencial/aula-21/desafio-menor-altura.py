# Desafio: encontre a menor altura entre 19, 13 e 22 cm. A solução deve mostrar 13.
# Comece pela primeira altura e compare com as demais.
alturas = [19, 13, 22]
menor = alturas[0]
for altura in alturas:
    if altura < menor:
        menor = altura
print(menor)

# Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
