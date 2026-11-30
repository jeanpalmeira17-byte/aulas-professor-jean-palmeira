void setup() {
    Serial.begin(9600);
    const char nome[] = "Rui";
    const char cidade[] = "Manaus";

    // Exercício: mostre um cartão no Monitor Serial a 9600 baud.
    // Solução: use print para os rótulos e println para terminar cada linha.
    Serial.print("Nome: ");
    Serial.println(nome);
    Serial.print("Cidade: ");
    Serial.println(cidade);
}

void loop() {
    // O cartão é exibido uma vez, ao iniciar.
}

// Aula 2 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/11/2026
