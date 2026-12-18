// Desafio: conte as mudas de 12, 25 e 31 cm com altura de pelo menos 25 cm. A solução deve mostrar 2.
void setup() {
    Serial.begin(9600);
    int alturas[] = {12, 25, 31};
    int quantidade = 0;
    // Os valores são fictícios. Conte apenas as alturas a partir de 25 cm.
    for (int i = 0; i < 3; i++) {
        if (alturas[i] >= 25) {
            quantidade++;
        }
    }
    Serial.println(quantidade);
}

void loop() {}

// Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
