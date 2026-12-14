void setup() {
    Serial.begin(9600);
    int fichas = 7;
    int minimo = 3;
    int maximo = 7;

    // O máximo faz parte da faixa: 7 atende a 3 ≤ fichas ≤ 7. Confira 1 no Monitor Serial.
    Serial.println(fichas >= minimo && fichas <= maximo);
}

void loop() {
    // Leia a saída uma vez a 9600 baud.
}

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
