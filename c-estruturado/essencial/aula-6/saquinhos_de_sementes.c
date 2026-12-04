#include <stdio.h>

int main(void) {
    int sementes = 18;
    int por_saquinho = 6;
    // Dividir o total pelo tamanho do grupo dá a quantidade de grupos.
    int saquinhos = sementes / por_saquinho;
    printf("Saquinhos completos: %d\n", saquinhos);
    return 0;
}

// Aula 6 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 04/12/2026
