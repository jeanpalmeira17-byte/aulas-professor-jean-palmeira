void setup() {
    Serial.begin(9600);
    int alturas[] = {15, 20, 25};
    int quantidade = 0;
    // Os valores são fictícios. Conte apenas as alturas a partir de 20 cm.
    for (int i = 0; i < 3; i++) {
        if (alturas[i] >= 20) {
            quantidade++;
        }
    }
    Serial.println(quantidade);
}

void loop() {}

// Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
