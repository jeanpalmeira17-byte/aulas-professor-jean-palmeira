void setup() {
    Serial.begin(9600);
    int naEstante = 8;
    int emprestados = 3;

    // Subtraia os emprestados e veja o saldo no Monitor Serial a 9600 baud.
    int restantes = naEstante - emprestados;
    Serial.print("Livros restantes: ");
    Serial.println(restantes);
}

void loop() {
    // O saldo é apresentado uma vez quando a placa inicia.
}

// Aula 4 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 02/12/2026
