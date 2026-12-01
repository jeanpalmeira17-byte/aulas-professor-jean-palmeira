void setup() {
    Serial.begin(9600);
    // Exercício: some 5 livros da estante e 2 recebidos.
    int naEstante = 5;
    int recebidos = 2;

    // Solução: calcule o total e confira 7 no Monitor Serial a 9600 baud.
    int total = naEstante + recebidos;
    Serial.print("Livros na estante: ");
    Serial.println(total);
}

void loop() {
    // O resultado aparece uma vez, na inicialização.
}

// Aula 3 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/12/2026
