void setup() {
    // Inicia a comunicação com o Monitor Serial a 9600 baud.
    Serial.begin(9600);
}

void loop() {
    // Envia a mensagem e espera um segundo antes de repetir.
    Serial.println("Olá, mundo!");
    delay(1000);
}

// Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/11/2026
