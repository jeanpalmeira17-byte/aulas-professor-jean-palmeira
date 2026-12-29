#include <stdio.h>

// Ao formar grupos de 5 com 38 fichas, sobram 3. O operador % calcula esse resto.
int sobra(int fichas, int tamanho) {
    return fichas % tamanho;
}

int main(void) {
    printf("%d\n", sobra(38, 5));
    return 0;
}

// Aula 31 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/12/2026
