#include <stdio.h>

int main(void) {
    int na_estante = 8;
    int emprestados = 3;

    // Tire os emprestados da quantidade inicial. %d exibe o resultado inteiro.
    int restantes = na_estante - emprestados;
    printf("Livros restantes: %d\n", restantes);
    return 0;
}

// Aula 4 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 02/12/2026
