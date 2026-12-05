void setup() {
    Serial.begin(9600);
    int etiquetas = 23;
    int porLote = 5;

    // Confira o quociente e o resto no Monitor Serial a 9600 baud.
    Serial.print("Lotes completos: ");
    Serial.println(etiquetas / porLote);
    Serial.print("Etiquetas avulsas: ");
    Serial.println(etiquetas % porLote);
}

void loop() {
    // O resumo é enviado uma vez ao iniciar.
}

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 05/12/2026
