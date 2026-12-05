void setup() {
    Serial.begin(9600);
    int sementes = 14;
    int porVaso = 4;

    // Use % para obter o resto. Confira o resultado no Monitor Serial a 9600 baud.
    Serial.print("Sementes que sobram: ");
    Serial.println(sementes % porVaso);
}

void loop() {
    // O resultado aparece uma vez, na inicialização.
}

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 05/12/2026
