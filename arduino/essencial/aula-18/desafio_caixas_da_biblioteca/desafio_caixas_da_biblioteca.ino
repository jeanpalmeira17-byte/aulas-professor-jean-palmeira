// Desafio: some 4, 1 e 6 cadernos. A solução soma as três quantidades e mostra 11.
void setup() {
    Serial.begin(9600);
    int caixas[] = {4, 1, 6};
    int total = 0;
    // Some as três caixas antes de mostrar o total no monitor serial.
    for (int i = 0; i < 3; i++) {
        total += caixas[i];
    }
    Serial.println(total);
}

void loop() {}
// Aula 18 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
