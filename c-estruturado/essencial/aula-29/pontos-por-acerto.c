#include <stdio.h>

// O produto dos dois parâmetros é devolvido ao programa principal.
int pontuar(int acertos, int valor) {
    return acertos * valor;
}

int main(void) {
    printf("%d\n", pontuar(4, 3));
    return 0;
}

// Aula 29 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 27/12/2026
