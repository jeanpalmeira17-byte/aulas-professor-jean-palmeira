#include <stdbool.h>
#include <stdio.h>

int main(void) {
    bool retirada = true;
    bool entrega = true;
    // O OU lógico também é verdadeiro quando as duas opções estão disponíveis.
    printf("Opcao disponivel (1 = sim, 0 = nao): %d\n", retirada || entrega);
    return 0;
}

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
