#include <stdio.h>

int main(void) {
    int alturas[] = {15, 20, 25};
    int quantidade = 0;
    // O if seleciona somente as alturas de pelo menos 20 cm.
    for (int i = 0; i < 3; i++) {
        if (alturas[i] >= 20) {
            quantidade++;
        }
    }
    printf("%d\n", quantidade);
    return 0;
}

// Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
