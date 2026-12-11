void setup() {
    Serial.begin(9600);
    bool reservada = true;
    // A mesa está reservada. Negar verdadeiro produz falso, então a mesa não está disponível.
    Serial.print("Mesa disponivel (1 = sim, 0 = nao): ");
    Serial.println(!reservada);
}

void loop() {
    // Confira a saída no Monitor Serial a 9600 baud.
}

// Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 11/12/2026
