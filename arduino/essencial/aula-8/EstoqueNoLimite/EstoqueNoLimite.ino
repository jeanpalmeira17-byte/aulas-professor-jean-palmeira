void setup() {
    Serial.begin(9600);
    int estoque = 6;
    int minimo = 6;
    // Quando há exatamente 6 cadernos, >= é verdadeiro porque inclui a igualdade.
    bool suficiente = estoque >= minimo;
    Serial.print("Estoque suficiente (1 = sim, 0 = nao): ");
    Serial.println(suficiente);
}

void loop() {
    // Confira o valor uma vez no Monitor Serial a 9600 baud.
}

// Aula 8 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 06/12/2026
