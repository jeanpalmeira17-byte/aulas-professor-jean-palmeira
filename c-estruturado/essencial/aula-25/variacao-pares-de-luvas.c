#include <stdio.h>

int main(void) {
    // Mostre o total de luvas a cada novo par em 4 etapas. Resultado esperado: 2, 4, 6, 8.
    // Cada par contém duas luvas. Multiplique o índice por 2.
    for (int i = 1; i <= 4; i++) {
        printf("%d\n", i * 2);
    }
    return 0;
}

// Aula 25 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
