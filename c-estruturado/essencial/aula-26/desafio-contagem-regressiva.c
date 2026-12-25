#include <stdio.h>

int main(void) {
    // Desafio: Conte de trás para frente até 1 em 5 etapas. Resultado esperado: 5, 4, 3, 2, 1.
    // Subtraia o índice do limite e acrescente 1 para incluir o último passo.
    for (int i = 1; i <= 5; i++) {
        printf("%d\n", 5 - i + 1);
    }
    return 0;
}

// Aula 26 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
