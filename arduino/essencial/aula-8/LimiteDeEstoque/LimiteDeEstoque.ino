void setup() {
    Serial.begin(9600);
    int estoque = 8;
    int minimo = 6;

    // Compare os valores. No Monitor Serial a 9600 baud, true aparece como 1.
    bool suficiente = estoque >= minimo;
    Serial.print("Estoque suficiente (1 = sim, 0 = nao): ");
    Serial.println(suficiente);
}

void loop() {
    // O resultado aparece uma vez ao iniciar.
}

// Aula 8 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 06/12/2026
