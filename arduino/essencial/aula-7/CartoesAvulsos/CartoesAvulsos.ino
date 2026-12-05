void setup() {
    Serial.begin(9600);
    // Exercício: agrupe 29 cartões em envelopes de 6 e descubra quantos sobram.
    int cartoes = 29;
    int porEnvelope = 6;
    // Solução: use % para calcular o resto da divisão, que é 5. Veja o resultado a 9600 baud.
    Serial.print("Cartões avulsos: ");
    Serial.println(cartoes % porEnvelope);
}

void loop() {
    // O resultado aparece uma vez na inicialização.
}

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 05/12/2026
