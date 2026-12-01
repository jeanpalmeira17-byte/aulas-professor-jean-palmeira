void setup() {
    Serial.begin(9600);
    int superior = 3;
    int inferior = 2;

    // Some as quantidades e veja o resultado no Monitor Serial a 9600 baud.
    int total = superior + inferior;
    Serial.print("Total de livros: ");
    Serial.println(total);
}

void loop() {
    // A mensagem aparece uma vez, ao iniciar.
}

// Aula 3 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/12/2026
