#include <stdio.h>
#include <stdbool.h>

int main(void) {
    int codigos[] = {101, 103, 109};
    bool encontrado = false;
    // Registre a ocorrência do código 105.
    for (int i = 0; i < 3; i++) {
        if (codigos[i] == 105) {
            encontrado = true;
        }
    }
    printf("%s\n", encontrado ? "Encontrado" : "Ausente");
    return 0;
}

// Aula 22 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 20/12/2026
