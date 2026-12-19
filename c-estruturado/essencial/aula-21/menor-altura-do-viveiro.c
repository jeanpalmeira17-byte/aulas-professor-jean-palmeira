#include <stdio.h>

int main(void) {
    int alturas[] = {18, 25, 21};
    int menor = alturas[0];
    // Comece na segunda posição, pois a primeira já está registrada.
    for (int i = 1; i < 3; i++) {
        if (alturas[i] < menor) {
            menor = alturas[i];
        }
    }
    printf("%d\n", menor);
    return 0;
}

// Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
