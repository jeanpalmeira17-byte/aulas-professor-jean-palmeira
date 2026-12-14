void setup() {
    Serial.begin(9600);
    int fichas = 5;
    // Combine as condições com && e confira 1 no Monitor Serial a 9600 baud.
    Serial.print("Dentro da faixa (1 = sim, 0 = nao): ");
    Serial.println(fichas >= 3 && fichas <= 7);
}

void loop() {
    // A comparação é exibida uma vez ao iniciar.
}

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
