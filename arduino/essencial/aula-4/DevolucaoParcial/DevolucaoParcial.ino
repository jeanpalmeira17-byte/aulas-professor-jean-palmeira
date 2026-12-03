void setup() {
    Serial.begin(9600);
    // Variação: calcule quantas caixas ainda precisam ser devolvidas. Solução: O sinal - calcula a diferença. A ordem dos valores importa.
    int primeiro = 10;
    int segundo = 4;
    int resultado = primeiro - segundo;
    Serial.print("Caixas para devolver: ");
    Serial.println(resultado);
}

void loop() {
    // Consulte o resultado no Monitor Serial a 9600 baud.
}

// Aula 4 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 03/12/2026
