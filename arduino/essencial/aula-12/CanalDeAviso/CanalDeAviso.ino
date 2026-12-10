void setup() {
    Serial.begin(9600);
    // Simule a disponibilidade dos canais. || vale 1 quando pelo menos um está disponível.
    bool email = false;
    bool sms = true;
    Serial.print("Pode enviar (1 = sim, 0 = nao): ");
    Serial.println(email || sms);
}

void loop() {
    // Leia o resultado no Monitor Serial a 9600 baud.
}

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
