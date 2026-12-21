#include <stdio.h>

int main(void) {
    int codigos[] = {101, 103, 109};
    int posicao = -1;
    // break encerra o laço quando a posição é encontrada.
    for (int i = 0; i < 3; i++) {
        if (codigos[i] == 103) {
            posicao = i;
            break;
        }
    }
    printf("%d\n", posicao);
    return 0;
}

// Aula 23 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
