void setup() {
    Serial.begin(9600);
    // Desafio: 12 livros cabem em uma caixa para 10? Não. O operador <= inclui a igualdade.
    bool cabe = 12 <= 10;
    Serial.println(cabe ? "Sim" : "Nao");
}

void loop() {}

// Aula 32 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/12/2026
