void setup() {
    Serial.begin(9600);
    // Ao formar grupos de 4 com 26 fichas, sobram 2. O operador % calcula esse resto.
    int fichas = 26;
    int tamanho = 4;
    Serial.println(fichas % tamanho);
}

void loop() {}

// Aula 31 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/12/2026
