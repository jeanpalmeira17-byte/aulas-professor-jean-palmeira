#include <stdio.h>

int main(void) {
    // Exercício: verifique se 6 crachás para 7 participantes indicam uma diferença.
    int contados = 6;
    int esperados = 7;
    // Solução: compare a contagem com a quantidade esperada. O resultado é verdadeiro. Em C, printf mostra 1.
    printf("Ha diferenca: %d\n", contados != esperados);
    return 0;
}

// Aula 15 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
