void setup() {
    Serial.begin(9600);
    // Exercício: verifique se 8 fichas cabem na faixa de 3 a 7. Solução: confira os dois limites. O limite superior falha.
    int fichas = 8;
    int minimo = 3;
    int maximo = 7;
    Serial.println(fichas >= minimo && fichas <= maximo);
}

void loop() {
    // Confira 0 no Monitor Serial a 9600 baud.
}

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
