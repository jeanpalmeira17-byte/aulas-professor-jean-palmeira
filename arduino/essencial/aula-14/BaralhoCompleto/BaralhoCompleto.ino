void setup() {
    Serial.begin(9600);
    // Exercício: descubra se as 12 cartas contadas correspondem às 12 esperadas.
    int contadas = 12;
    int esperadas = 12;
    // Solução: compare com == e confira o 1 no Monitor Serial a 9600 baud.
    Serial.print("Baralho completo (1 = sim, 0 = nao): ");
    Serial.println(contadas == esperadas);
}

void loop() {
    // O resultado é exibido uma vez quando a placa inicia.
}

// Aula 14 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 12/12/2026
