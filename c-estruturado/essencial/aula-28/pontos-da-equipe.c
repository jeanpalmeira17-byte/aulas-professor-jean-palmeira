#include <stdio.h>

// O tipo int indica que a função devolve um número inteiro.
int pontuacao(int primeira, int segunda) {
    return primeira + segunda;
}

int main(void) {
    printf("%d\n", pontuacao(7, 5));
    return 0;
}

// Aula 28 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 26/12/2026
