#include <stdio.h>

int main(void) {
    int etiquetas = 23;
    int por_lote = 5;

    // Com int, / dá a quantidade de lotes completos e % dá a sobra.
    printf("Lotes completos: %d\n", etiquetas / por_lote);
    printf("Etiquetas avulsas: %d\n", etiquetas % por_lote);
    return 0;
}

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 05/12/2026
