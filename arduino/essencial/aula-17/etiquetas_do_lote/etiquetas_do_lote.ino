void setup() {
    Serial.begin(9600);
    // O monitor serial mostra as etiquetas de 2 a 4.
    for (int caixa = 2; caixa <= 4; caixa++) {
        Serial.print("Caixa ");
        Serial.println(caixa);
    }
}

void loop() {}
// Aula 17 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 15/12/2026
