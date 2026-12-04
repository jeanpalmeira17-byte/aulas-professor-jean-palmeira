#include <stdio.h>

int main(void) {
    // Exercício: divida 24 mudas igualmente entre 8 canteiros.
    int mudas = 24;
    int canteiros = 8;
    // Solução: divida o total pela quantidade de canteiros para obter 3 mudas em cada.
    int por_canteiro = mudas / canteiros;
    printf("Mudas por canteiro: %d\n", por_canteiro);
    return 0;
}

// Aula 6 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 04/12/2026
