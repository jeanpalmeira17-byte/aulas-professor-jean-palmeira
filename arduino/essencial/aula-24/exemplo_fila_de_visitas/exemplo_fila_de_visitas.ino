void setup() {
    Serial.begin(9600);
    // Numere as visitas a partir de 1 em 3 etapas. Resultado esperado: 1, 2, 3.
    // O contador começa em 1 e avança uma unidade por vez.
    for (int i = 1; i <= 3; i++) {
        Serial.println(i);
    }
}

void loop() {}

// Aula 24 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
