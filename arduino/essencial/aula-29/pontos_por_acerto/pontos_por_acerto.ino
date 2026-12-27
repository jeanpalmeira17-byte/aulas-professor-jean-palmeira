// A função calcula a pontuação antes da impressão no monitor serial.
int pontuar(int acertos, int valor) {
    return acertos * valor;
}

void setup() {
    Serial.begin(9600);
    Serial.println(pontuar(4, 3));
}

void loop() {}

// Aula 29 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 27/12/2026
