void setup() {
    Serial.begin(9600);
    // O monitor serial mostra cada número uma vez.
    for (int caixa = 1; caixa <= 3; caixa++) {
        Serial.print("Caixa ");
        Serial.println(caixa);
    }
}

void loop() {}
// Aula 17 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 15/12/2026
