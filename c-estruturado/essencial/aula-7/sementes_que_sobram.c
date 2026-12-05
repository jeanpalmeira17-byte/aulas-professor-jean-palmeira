#include <stdio.h>

int main(void) {
    int sementes = 14;
    int por_vaso = 4;

    // Com inteiros positivos, % calcula quantos itens sobram.
    int sobras = sementes % por_vaso;
    printf("Sementes que sobram: %d\n", sobras);
    return 0;
}

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 05/12/2026
