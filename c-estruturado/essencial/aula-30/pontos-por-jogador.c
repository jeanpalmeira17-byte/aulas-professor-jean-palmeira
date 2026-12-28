#include <stdio.h>

// Divida 35 pontos entre 5 jogadores. Cada jogador recebe 7 pontos.
int repartir(int pontos, int jogadores) {
    return pontos / jogadores;
}

int main(void) {
    printf("%d\n", repartir(35, 5));
    return 0;
}

// Aula 30 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/12/2026
