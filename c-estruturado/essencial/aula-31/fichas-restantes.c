#include <stdio.h>

// Ao formar grupos de 4 com 26 fichas, sobram 2. O operador % calcula esse resto.
int sobra(int fichas, int tamanho) {
    return fichas % tamanho;
}

int main(void) {
    printf("%d\n", sobra(26, 4));
    return 0;
}

// Aula 31 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/12/2026
