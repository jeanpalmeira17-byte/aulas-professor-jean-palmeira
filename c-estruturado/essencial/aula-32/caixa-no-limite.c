#include <stdio.h>
#include <stdbool.h>

// Variação: 10 livros cabem em uma caixa para 10? Sim. O operador <= inclui a igualdade.
bool cabe(int livros, int limite) {
    return livros <= limite;
}

int main(void) {
    printf("%s\n", cabe(10, 10) ? "Sim" : "Não");
    return 0;
}

// Aula 32 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/12/2026
