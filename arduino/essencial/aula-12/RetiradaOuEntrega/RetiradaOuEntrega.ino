void setup() {
    Serial.begin(9600);
    bool retirada = true;
    bool entrega = true;
    // O OU lógico também é verdadeiro quando as duas opções estão disponíveis. O Monitor Serial mostra 1 neste caso.
    Serial.print("Opcao disponivel (1 = sim, 0 = nao): ");
    Serial.println(retirada || entrega);
}

void loop() {
    // Leia o resultado a 9600 baud.
}

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
