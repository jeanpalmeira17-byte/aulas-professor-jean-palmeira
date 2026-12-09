void setup() {
    Serial.begin(9600);
    bool salaLivre = true;
    bool horarioConfirmado = true;

    // && exige as duas condições. O Monitor Serial mostra 1 para verdadeiro.
    Serial.print("Reserva pronta (1 = sim, 0 = nao): ");
    Serial.println(salaLivre && horarioConfirmado);
}

void loop() {
    // Leia o resultado uma vez no Monitor Serial a 9600 baud.
}

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
