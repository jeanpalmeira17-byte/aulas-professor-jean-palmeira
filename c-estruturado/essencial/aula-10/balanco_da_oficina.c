#include <stdio.h>

int main(void) {
    // Confira se 4 peças atingem a meta de 6. if executa um bloco quando a condição é verdadeira e else executa o outro quando é falsa.
    int quantidade = 4;
    int meta = 6;

    if (quantidade >= meta) {
        puts("Meta atingida");
    } else {
        puts("Meta pendente");
    }
    return 0;
}

// Aula 10 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 08/12/2026
