#include <stdio.h>
#include <stdbool.h>

int main(void) {
    bool projetor_disponivel = true;
    bool cabo_conectado = false;

    // O projetor está disponível, mas falta o cabo. Com apenas uma condição verdadeira, o resultado é falso.
    bool pronto = projetor_disponivel && cabo_conectado;
    printf("Equipamento pronto (1 = sim, 0 = nao): %d\n", pronto);
    return 0;
}

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
