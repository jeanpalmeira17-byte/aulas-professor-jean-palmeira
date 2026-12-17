// Desafio: encontre a média de 17, 21 e 28 graus. A solução soma 66 e divide por 3 para obter 22.
void setup() {
    Serial.begin(9600);
    int leituras[] = {17, 21, 28};
    int soma = 0;
    for (int i = 0; i < 3; i++) {
        soma += leituras[i];
    }
    // Mostre a média das três leituras fictícias no monitor serial.
    Serial.println(soma / 3.0, 1);
}

void loop() {}

// Aula 19 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 17/12/2026
