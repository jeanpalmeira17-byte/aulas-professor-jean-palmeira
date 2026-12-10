#include <stdbool.h>
#include <stdio.h>

int main(void) {
    // Exercício: verifique se há material para consulta quando o livro e a apostila estão indisponíveis.
    bool livro_disponivel = false;
    bool apostila_disponivel = false;

    // Solução: o OU lógico é falso quando as duas alternativas são falsas. A saída numérica é 0.
    bool pode_consultar = livro_disponivel || apostila_disponivel;
    printf("Material disponivel (1 = sim, 0 = nao): %d\n", pode_consultar);
    return 0;
}

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
