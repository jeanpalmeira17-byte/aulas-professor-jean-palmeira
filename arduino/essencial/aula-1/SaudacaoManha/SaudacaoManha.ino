void setup() {
    // Abra o Monitor Serial a 9600 baud. setup roda uma vez ao iniciar.
    Serial.begin(9600);
    const char nome[] = "Ana";
    Serial.print("Olá, ");
    Serial.print(nome);
    Serial.println("!");
}

void loop() {
    // A saudação é enviada uma vez, em setup.
}

// Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/11/2026
