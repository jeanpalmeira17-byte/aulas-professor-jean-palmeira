void setup() {
    Serial.begin(9600);
    // Calcule quantos lápis há em 3 pacotes com 4 lápis em cada. Solução: O sinal * multiplica a quantidade de grupos pelo número de itens em cada grupo.
    int primeiro = 3;
    int segundo = 4;
    int resultado = primeiro * segundo;
    Serial.print("Total de lápis: ");
    Serial.println(resultado);
}

void loop() {
    // Consulte o resultado no Monitor Serial a 9600 baud.
}

// Aula 5 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 03/12/2026
