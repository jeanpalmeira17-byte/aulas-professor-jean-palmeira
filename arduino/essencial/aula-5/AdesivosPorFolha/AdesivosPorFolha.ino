void setup() {
    Serial.begin(9600);
    // Variação: calcule quantos adesivos há em 5 folhas com 6 adesivos em cada. Solução: O sinal * multiplica a quantidade de grupos pelo número de itens em cada grupo.
    int primeiro = 5;
    int segundo = 6;
    int resultado = primeiro * segundo;
    Serial.print("Total de adesivos: ");
    Serial.println(resultado);
}

void loop() {
    // Consulte o resultado no Monitor Serial a 9600 baud.
}

// Aula 5 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 03/12/2026
