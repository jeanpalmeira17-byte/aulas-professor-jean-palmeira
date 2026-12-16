void setup() {
    Serial.begin(9600);
    int caixas[] = {2, 0, 5};
    int total = 0;
    // A caixa vazia contribui com zero. Some as três caixas antes de mostrar o total no monitor serial.
    for (int i = 0; i < 3; i++) {
        total += caixas[i];
    }
    Serial.println(total);
}

void loop() {}
// Aula 18 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
