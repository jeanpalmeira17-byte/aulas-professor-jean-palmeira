void setup() {
    Serial.begin(9600);
    int contados = 8;
    int esperados = 8;
    // As quantidades são iguais. Confira o 0 no Monitor Serial a 9600 baud.
    Serial.print("Ha diferenca (1 = sim, 0 = nao): ");
    Serial.println(contados != esperados);
}

void loop() {
    // A saída é exibida uma vez ao ligar a placa.
}

// Aula 15 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
