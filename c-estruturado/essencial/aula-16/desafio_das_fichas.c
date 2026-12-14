#include <stdio.h>

int main(void) {
    // Exercício: verifique se 8 fichas cabem na faixa de 3 a 7. Solução: confira os dois limites. O limite superior falha.
    int fichas = 8;
    int minimo = 3;
    int maximo = 7;
    printf("Dentro da faixa (1 = sim, 0 = nao): %d\n", fichas >= minimo && fichas <= maximo);
    return 0;
}

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
