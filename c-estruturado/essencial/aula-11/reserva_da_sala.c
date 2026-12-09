#include <stdio.h>
#include <stdbool.h>

int main(void) {
    bool sala_livre = true;
    bool horario_confirmado = true;

    // A reserva só fica pronta quando as duas condições são verdadeiras.
    bool reserva_pronta = sala_livre && horario_confirmado;
    printf("Reserva pronta (1 = sim, 0 = nao): %d\n", reserva_pronta);
    return 0;
}

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
