void setup() {
    Serial.begin(9600);
    // Exercício: calcule quantas mudas cabem em 4 bandejas com 6 mudas cada.
    int bandejas = 4;
    int mudasPorBandeja = 6;
    // Solução: multiplique o número de bandejas pela quantidade em cada uma. Confira o valor no Monitor Serial a 9600 baud.
    Serial.print("Total de mudas: ");
    Serial.println(bandejas * mudasPorBandeja);
}

void loop() {
    // O resultado é exibido uma vez, na inicialização.
}

// Aula 5 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 03/12/2026
