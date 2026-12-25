void setup() {
    Serial.begin(9600);
    // Mostre o total de luvas a cada novo par em 4 etapas. Resultado esperado: 2, 4, 6, 8.
    // Cada par contém duas luvas. Multiplique o índice por 2.
    for (int i = 1; i <= 4; i++) {
        Serial.println(i * 2);
    }
}

void loop() {}

// Aula 25 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
