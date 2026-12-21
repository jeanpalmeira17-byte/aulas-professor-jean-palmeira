// Desafio: procure o código 110 na lista 103, 103 e 109. A solução mantém a posição -1, pois o código está ausente.
#include <stdio.h>

int main(void) {
    int codigos[] = {103, 103, 109};
    int posicao = -1;
    // break encerra o laço quando a posição é encontrada.
    for (int i = 0; i < 3; i++) {
        if (codigos[i] == 110) {
            posicao = i;
            break;
        }
    }
    printf("%d\n", posicao);
    return 0;
}

// Aula 23 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
