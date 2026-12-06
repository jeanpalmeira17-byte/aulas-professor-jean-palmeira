#include <stdio.h>

int main(void) {
    int estoque = 8;
    int minimo = 6;

    // Em C, a comparação produz 1 quando verdadeira e 0 quando falsa.
    int suficiente = estoque >= minimo;
    printf("Estoque suficiente (1 = sim, 0 = não): %d\n", suficiente);
    return 0;
}

// Aula 8 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 06/12/2026
