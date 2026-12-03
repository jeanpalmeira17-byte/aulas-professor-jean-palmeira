void setup() {
    Serial.begin(9600);
    // Desafio: descubra quantos marcadores sobram ao distribuir 5 de um total de 12. Solução: O sinal - calcula a diferença. A ordem dos valores importa.
    int primeiro = 12;
    int segundo = 5;
    int resultado = primeiro - segundo;
    Serial.print("Marcadores restantes: ");
    Serial.println(resultado);
}

void loop() {
    // Consulte o resultado no Monitor Serial a 9600 baud.
}

// Aula 4 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 03/12/2026
