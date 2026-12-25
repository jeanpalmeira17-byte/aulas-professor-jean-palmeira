void setup() {
    Serial.begin(9600);
    // Numere as visitas a partir de 1 em 4 etapas. Resultado esperado: 1, 2, 3, 4.
    // O contador começa em 1 e avança uma unidade por vez.
    for (int i = 1; i <= 4; i++) {
        Serial.println(i);
    }
}

void loop() {}

// Aula 24 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
