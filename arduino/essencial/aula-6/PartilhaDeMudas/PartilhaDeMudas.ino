void setup() {
    Serial.begin(9600);
    // Exercício: divida 24 mudas igualmente entre 8 canteiros.
    int mudas = 24;
    int canteiros = 8;
    // Solução: divida o total pela quantidade de canteiros para obter 3 mudas em cada.
    Serial.print("Mudas por canteiro: ");
    Serial.println(mudas / canteiros);
}

void loop() {
    // O resultado aparece uma vez no Monitor Serial a 9600 baud.
}

// Aula 6 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 04/12/2026
