#include <stdio.h>

int main(void) {
    int fichas = 7;
    int minimo = 3;
    int maximo = 7;

    // O máximo faz parte da faixa: 7 atende a 3 ≤ fichas ≤ 7.
    int dentro = fichas >= minimo && fichas <= maximo;
    printf("Dentro da faixa (1 = sim, 0 = nao): %d\n", dentro);
    return 0;
}

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
