void setup() {
    Serial.begin(9600);
    // Exercício: confira se 3 figurinhas atingem a meta de 5. Solução: if executa o bloco apenas quando a comparação é verdadeira.
    int quantidade = 3;
    int meta = 5;
    if (quantidade >= meta) {
        Serial.println("Meta atingida");
    }
}

void loop() {
    // Abra o Monitor Serial a 9600 baud e reinicie a placa.
}

// Aula 9 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 08/12/2026
