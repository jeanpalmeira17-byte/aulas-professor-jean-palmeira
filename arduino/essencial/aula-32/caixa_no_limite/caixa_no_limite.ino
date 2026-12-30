void setup() {
    Serial.begin(9600);
    // Variação: 10 livros cabem em uma caixa para 10? Sim. O operador <= inclui a igualdade.
    bool cabe = 10 <= 10;
    Serial.println(cabe ? "Sim" : "Nao");
}

void loop() {}

// Aula 32 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/12/2026
