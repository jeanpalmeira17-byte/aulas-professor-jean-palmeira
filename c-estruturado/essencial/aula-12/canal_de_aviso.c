#include <stdbool.h>
#include <stdio.h>

int main(void) {
    // O aviso pode ser enviado por e-mail ou SMS. Basta um canal disponível.
    bool email = false;
    bool sms = true;
    printf("Pode enviar (1 = sim, 0 = nao): %d\n", email || sms);
    return 0;
}

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
