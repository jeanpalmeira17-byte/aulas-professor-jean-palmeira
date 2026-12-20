// Desafio: procure o código 109 no catálogo. A solução deve indicar que ele existe.
void setup() {
    Serial.begin(9600);
    int codigos[] = {101, 103, 109};
    bool encontrado = false;
    // Simule a procura de um código de etiqueta em uma lista.
    for (int i = 0; i < 3; i++) {
        if (codigos[i] == 109) {
            encontrado = true;
        }
    }
    Serial.println(encontrado ? "Encontrado" : "Ausente");
}

void loop() {}

// Aula 22 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 20/12/2026
