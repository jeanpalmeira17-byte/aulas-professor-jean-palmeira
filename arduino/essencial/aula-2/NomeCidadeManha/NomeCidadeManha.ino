void setup() {
    Serial.begin(9600);
    const char nome[] = "Ana";
    const char cidade[] = "Recife";

    // print mantém nome e cidade na mesma linha do Monitor Serial.
    Serial.print("Olá, ");
    Serial.print(nome);
    Serial.print(", de ");
    Serial.print(cidade);
    Serial.println('!');
}

void loop() {
    // A saudação aparece uma vez. Use 9600 baud no Monitor Serial.
}

// Aula 2 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/11/2026
