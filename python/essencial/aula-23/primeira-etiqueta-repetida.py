# Encontre o primeiro índice do código 103. -1 indica ausência.
codigos = [103, 103, 109]
posicao = -1
for indice in range(len(codigos)):
    if codigos[indice] == 103:
        posicao = indice
        break  # Encerra a busca assim que encontra o código.
print(posicao)

# Aula 23 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
