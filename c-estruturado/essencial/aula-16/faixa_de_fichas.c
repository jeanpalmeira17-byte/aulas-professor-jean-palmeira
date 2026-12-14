#include <stdio.h>

int main(void) {
    int fichas = 5;
    int minimo = 3;
    int maximo = 7;
    // Para ficar na faixa de 3 a 7, o valor precisa atender aos dois limites, incluindo as pontas.
    int na_faixa = fichas >= minimo && fichas <= maximo;
    printf("Dentro da faixa (1 = sim, 0 = nao): %d\n", na_faixa);
    return 0;
}

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
