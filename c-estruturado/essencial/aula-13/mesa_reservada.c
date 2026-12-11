#include <stdbool.h>
#include <stdio.h>

int main(void) {
    bool reservada = true;
    // A mesa está reservada. Negar verdadeiro produz falso, então a mesa não está disponível.
    bool disponivel = !reservada;
    printf("Mesa disponivel (1 = sim, 0 = nao): %d\n", disponivel);
    return 0;
}

// Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 11/12/2026
