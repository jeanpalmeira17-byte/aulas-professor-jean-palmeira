#include <stdio.h>
#include <stdbool.h>

// Variação: com 12 anos e 0 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
bool pode_inscrever(int idade, int vagas) {
    return idade >= 12 && vagas > 0;
}

int main(void) {
    printf("%s\n", pode_inscrever(12, 0) ? "Sim" : "Nao");
    return 0;
}

// Aula 33 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
