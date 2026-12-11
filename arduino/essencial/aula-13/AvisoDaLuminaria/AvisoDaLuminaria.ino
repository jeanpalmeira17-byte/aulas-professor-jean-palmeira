void setup() {
    Serial.begin(9600);
    // Exercício: descubra se uma luminária desligada precisa ser ligada. Solução: inverta o estado atual. O estado é simulado.
    bool ligada = false;
    Serial.print("Precisa ligar (1 = sim, 0 = nao): ");
    Serial.println(!ligada);
}

void loop() {
    // Leia o resultado no Monitor Serial a 9600 baud.
}

// Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 11/12/2026
