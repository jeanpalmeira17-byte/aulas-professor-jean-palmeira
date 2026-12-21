# Desafio: procure o código 110 na lista 103, 103 e 109. A solução mantém a posição -1, pois o código está ausente.
# Encontre o primeiro índice do código 110. -1 indica ausência.
codigos = [103, 103, 109]
posicao = -1
for indice in range(len(codigos)):
    if codigos[indice] == 110:
        posicao = indice
        break  # Encerra a busca assim que encontra o código.
print(posicao)

# Aula 23 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
