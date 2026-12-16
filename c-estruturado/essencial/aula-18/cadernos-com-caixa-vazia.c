#include <stdio.h>

int main(void) {
    int quantidades[] = {2, 0, 5};
    int total = 0;
    // A caixa vazia contribui com zero. Os índices 0, 1 e 2 acessam as três caixas.
    for (int i = 0; i < 3; i++) {
        total += quantidades[i];
    }
    printf("%d\n", total);
    return 0;
}
// Aula 18 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
