void setup() {
    Serial.begin(9600);
    // Desafio: Conte de trás para frente até 1 em 5 etapas. Resultado esperado: 5, 4, 3, 2, 1.
    // Subtraia o índice do limite e acrescente 1 para incluir o último passo.
    for (int i = 1; i <= 5; i++) {
        Serial.println(5 - i + 1);
    }
}

void loop() {}

// Aula 26 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
