#include <stdbool.h>
#include <stdio.h>

int main(void) {
    // Exercício: uma caixa só pode sair quando está lacrada e etiquetada.
    bool lacrada = false;
    bool etiquetada = true;
    // Solução: combine os requisitos com o operador lógico E. Se um for falso, a saída fica pendente.
    bool pronta = lacrada && etiquetada;
    printf("Caixa pronta (1 = sim, 0 = nao): %d\n", pronta);
    return 0;
}

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
