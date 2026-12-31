#include <stdio.h>
#include <stdbool.h>

// Desafio: com 11 anos e 2 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
bool pode_inscrever(int idade, int vagas) {
    return idade >= 12 && vagas > 0;
}

int main(void) {
    printf("%s\n", pode_inscrever(11, 2) ? "Sim" : "Nao");
    return 0;
}

// Aula 33 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
