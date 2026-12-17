// Desafio: encontre a média de 17, 21 e 28 graus. A solução soma 66 e divide por 3 para obter 22.
#include <stdio.h>

int main(void) {
    int leituras[] = {17, 21, 28};
    int soma = 0;
    for (int i = 0; i < 3; i++) {
        soma += leituras[i];
    }
    // O divisor decimal evita truncar médias fracionárias.
    printf("%.1f\n", soma / 3.0);
    return 0;
}

// Aula 19 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 17/12/2026
