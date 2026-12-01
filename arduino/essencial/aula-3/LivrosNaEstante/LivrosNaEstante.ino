void setup() {
    Serial.begin(9600);
    // int guarda a quantidade. O Monitor Serial deve estar a 9600 baud.
    int livros = 3;
    Serial.print("Livros na estante: ");
    Serial.println(livros);
}

void loop() {
    // A contagem é exibida uma vez na inicialização.
}

// Aula 3 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/12/2026
