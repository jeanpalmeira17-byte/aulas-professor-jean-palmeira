// Desafio: conte as mudas de 12, 25 e 31 cm com altura de pelo menos 25 cm. A solução deve mostrar 2.
#include <stdio.h>

int main(void) {
    int alturas[] = {12, 25, 31};
    int quantidade = 0;
    // O if seleciona somente as alturas maiores ou iguais a 25 cm.
    for (int i = 0; i < 3; i++) {
        if (alturas[i] >= 25) {
            quantidade++;
        }
    }
    printf("%d\n", quantidade);
    return 0;
}

// Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
