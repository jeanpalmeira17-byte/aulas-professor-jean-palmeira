void setup() {
    Serial.begin(9600);
    int contadas = 4;
    int esperadas = 6;
    // Compare com != e veja a divergência como 1 no Monitor Serial.
    Serial.print("Quantidades diferentes (1 = sim, 0 = nao): ");
    Serial.println(contadas != esperadas);
}

void loop() {
    // Leia o resultado a 9600 baud.
}

// Aula 15 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
