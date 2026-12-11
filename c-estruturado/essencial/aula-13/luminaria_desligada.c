#include <stdbool.h>
#include <stdio.h>

int main(void) {
    // Exercício: descubra se uma luminária desligada precisa ser ligada. Solução: inverta o estado atual.
    bool ligada = false;
    bool precisa_ligar = !ligada;
    printf("Precisa ligar (1 = sim, 0 = nao): %d\n", precisa_ligar);
    return 0;
}

// Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 11/12/2026
