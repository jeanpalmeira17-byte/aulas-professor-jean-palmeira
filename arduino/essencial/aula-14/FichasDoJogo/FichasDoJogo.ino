void setup() {
    Serial.begin(9600);
    int contadas = 5;
    int esperadas = 5;

    // Compare a quantidade contada (5) com a esperada (5). Leia 1 ou 0 a 9600 baud.
    Serial.print("Quantidades iguais (1 = sim, 0 = nao): ");
    Serial.println(contadas == esperadas);
}

void loop() {
    // A comparação aparece uma vez ao iniciar.
}

// Aula 14 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 12/12/2026
