void setup() {
    Serial.begin(9600);
    // Desafio: mostre as etiquetas de 4 a 6 no monitor serial. A solução ajusta o início e o limite.
    for (int caixa = 4; caixa <= 6; caixa++) {
        Serial.print("Caixa ");
        Serial.println(caixa);
    }
}

void loop() {}
// Aula 17 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 15/12/2026
