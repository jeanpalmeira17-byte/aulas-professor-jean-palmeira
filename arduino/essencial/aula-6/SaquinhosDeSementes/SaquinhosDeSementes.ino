void setup() {
    Serial.begin(9600);
    int sementes = 18;
    int porSaquinho = 6;
    // Divida o total pelo tamanho de cada grupo. Confira o resultado a 9600 baud.
    Serial.print("Saquinhos completos: ");
    Serial.println(sementes / porSaquinho);
}

void loop() {
    // Exiba a contagem apenas ao iniciar.
}

// Aula 6 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 04/12/2026
