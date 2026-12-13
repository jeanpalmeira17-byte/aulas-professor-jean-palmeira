#include <stdio.h>

int main(void) {
    // Compare 8 lápis contados com 8 esperados. Como as quantidades coincidem, a comparação de diferença dá falso.
    int contados = 8;
    int esperados = 8;
    printf("Ha diferenca (1 = sim, 0 = nao): %d\n", contados != esperados);
    return 0;
}

// Aula 15 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
