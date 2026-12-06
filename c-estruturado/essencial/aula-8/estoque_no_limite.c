#include <stdio.h>

int main(void) {
    int estoque = 6;
    int minimo = 6;

    // Quando há exatamente 6 cadernos, >= é verdadeiro porque inclui a igualdade. Em C, a comparação vale 1.
    int suficiente = estoque >= minimo;
    printf("Estoque suficiente (1 = sim, 0 = não): %d\n", suficiente);
    return 0;
}

// Aula 8 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 06/12/2026
