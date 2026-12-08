#include <stdio.h>

int main(void) {
    // Exercício: confira se 9 ingressos atingem a meta de 9. Solução: if executa um bloco quando a condição é verdadeira e else executa o outro quando é falsa.
    int quantidade = 9;
    int meta = 9;

    if (quantidade >= meta) {
        puts("Meta atingida");
    } else {
        puts("Meta pendente");
    }
    return 0;
}

// Aula 10 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 08/12/2026
