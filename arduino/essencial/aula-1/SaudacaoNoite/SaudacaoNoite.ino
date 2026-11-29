void setup() {
    Serial.begin(9600);
    // Exercício: troque o nome e o período da saudação no Monitor Serial.
    const char nome[] = "Bia";

    // Solução: grave as partes na mesma linha e finalize com println.
    Serial.print("Boa noite, ");
    Serial.print(nome);
    Serial.println('!');
}

void loop() {
    // A saudação aparece uma vez. Use 9600 baud no Monitor Serial.
}

// Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/11/2026
