void setup() {
    Serial.begin(9600);
    // Confira se 8 garrafas atingem a meta de 6. if executa um bloco quando a condição é verdadeira e else executa o outro quando é falsa.
    int quantidade = 8;
    int meta = 6;
    if (quantidade >= meta) {
        Serial.println("Meta atingida");
    } else {
        Serial.println("Meta pendente");
    }
}

void loop() {
    // Abra o Monitor Serial a 9600 baud e reinicie a placa.
}

// Aula 10 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 08/12/2026
