#include <stdbool.h>
#include <stdio.h>

int main(void) {
    bool ocupada = false;

    // ! inverte a condição. O printf apresenta o resultado como 1 ou 0.
    bool livre = !ocupada;
    printf("Sala livre (1 = sim, 0 = nao): %d\n", livre);
    return 0;
}

// Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 11/12/2026
