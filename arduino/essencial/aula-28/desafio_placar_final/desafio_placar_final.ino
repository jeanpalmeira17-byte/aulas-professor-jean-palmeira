// Desafio: some 9 e 4 pontos. A solução deve mostrar 13.
// A função soma dois valores fictícios antes de enviá-los ao monitor serial.
int pontuacao(int primeira, int segunda) {
    return primeira + segunda;
}

void setup() {
    Serial.begin(9600);
    Serial.println(pontuacao(9, 4));
}

void loop() {}

// Aula 28 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 26/12/2026
