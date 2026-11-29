#include <stdio.h>

int main(void) {
    const char periodo[] = "tarde";
    const char nome[] = "Lia";

    // Cada %s recebe um texto, na mesma ordem dos argumentos.
    printf("Boa %s, %s!\n", periodo, nome);
    return 0;
}

// Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/11/2026
