void setup() {
    Serial.begin(9600);
    int alturas[] = {18, 25, 21};
    int menor = alturas[0];
    // As alturas são fictícias. Encontre o menor valor e mostre no monitor serial.
    for (int i = 1; i < 3; i++) {
        if (alturas[i] < menor) {
            menor = alturas[i];
        }
    }
    Serial.println(menor);
}

void loop() {}

// Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
