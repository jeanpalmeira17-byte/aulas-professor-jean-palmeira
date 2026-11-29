void setup() {
    // Abra o Monitor Serial a 9600 baud.
    Serial.begin(9600);
    const char nome[] = "Lia";

    // print mantém os pedaços na mesma linha; println encerra a linha.
    Serial.print("Boa tarde, ");
    Serial.print(nome);
    Serial.println('!');
}

void loop() {
    // A saudação é enviada apenas uma vez, na inicialização.
}

// Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/11/2026
