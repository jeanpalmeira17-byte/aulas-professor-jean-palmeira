// Desafio: some 9 e 4 pontos. A solução deve mostrar 13.
#include <stdio.h>

// O tipo int indica que a função devolve um número inteiro.
int pontuacao(int primeira, int segunda) {
    return primeira + segunda;
}

int main(void) {
    printf("%d\n", pontuacao(9, 4));
    return 0;
}

// Aula 28 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 26/12/2026
