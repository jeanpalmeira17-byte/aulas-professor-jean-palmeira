void setup() {
    Serial.begin(9600);
    bool projetorDisponivel = true;
    bool caboConectado = false;

    // Valores de exemplo. && combina os dois requisitos e retorna false.
    bool pronto = projetorDisponivel && caboConectado;
    Serial.print("Equipamento pronto (1 = sim, 0 = nao): ");
    Serial.println(pronto);
}

void loop() {
    // Confira a saída no Monitor Serial a 9600 baud.
}

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
