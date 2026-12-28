#include <stdio.h>

// Divida 24 pontos entre 4 jogadores. Cada jogador recebe 6 pontos.
int repartir(int pontos, int jogadores) {
    return pontos / jogadores;
}

int main(void) {
    printf("%d\n", repartir(24, 4));
    return 0;
}

// Aula 30 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/12/2026
