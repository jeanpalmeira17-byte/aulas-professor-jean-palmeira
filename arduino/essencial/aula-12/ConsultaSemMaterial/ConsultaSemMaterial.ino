void setup() {
    Serial.begin(9600);
    // Exercício: verifique se há material para consulta quando o livro e a apostila estão indisponíveis.
    bool livroDisponivel = false;
    bool apostilaDisponivel = false;

    // Solução: o OU lógico é falso quando as duas alternativas são falsas. Confira 0 no Monitor Serial a 9600 baud.
    Serial.print("Material disponivel (1 = sim, 0 = nao): ");
    Serial.println(livroDisponivel || apostilaDisponivel);
}

void loop() {
    // A mensagem é exibida uma vez, ao iniciar a placa.
}

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
