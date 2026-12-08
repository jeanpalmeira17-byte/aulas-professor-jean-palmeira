void setup() {
    Serial.begin(9600);
    // Confira se 12 páginas atingem a meta de 10. if executa o bloco apenas quando a comparação é verdadeira.
    int quantidade = 12;
    int meta = 10;
    if (quantidade >= meta) {
        Serial.println("Meta atingida");
    }
}

void loop() {
    // Abra o Monitor Serial a 9600 baud e reinicie a placa.
}

// Aula 9 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 08/12/2026
