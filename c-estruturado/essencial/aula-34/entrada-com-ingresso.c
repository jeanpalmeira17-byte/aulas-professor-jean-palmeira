#include <stdio.h>
#include <stdbool.h>

// Variação: com convite 0 e ingresso 1, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: sim.
bool pode_entrar(int convite, int ingresso) {
    return convite == 1 || ingresso == 1;
}

int main(void) {
    printf("%s\n", pode_entrar(0, 1) ? "Sim" : "Nao");
    return 0;
}

// Aula 34 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
