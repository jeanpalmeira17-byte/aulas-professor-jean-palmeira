#include <stdio.h>

int main(void) {
    // Exercício: agrupe 29 cartões em envelopes de 6 e descubra quantos sobram.
    int cartoes = 29;
    int por_envelope = 6;
    // Solução: use % para calcular o resto da divisão, que é 5.
    printf("Cartões avulsos: %d\n", cartoes % por_envelope);
    return 0;
}

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 05/12/2026
