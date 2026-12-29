void setup() {
    Serial.begin(9600);
    // Ao formar grupos de 5 com 38 fichas, sobram 3. O operador % calcula esse resto.
    int fichas = 38;
    int tamanho = 5;
    Serial.println(fichas % tamanho);
}

void loop() {}

// Aula 31 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/12/2026
