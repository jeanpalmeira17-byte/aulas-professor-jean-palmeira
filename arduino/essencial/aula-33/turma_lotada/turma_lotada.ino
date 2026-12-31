void setup() {
    Serial.begin(9600);
    // Variação: com 12 anos e 0 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
    int idade = 12;
    int vagas = 0;
    bool aceita = idade >= 12 && vagas > 0;
    Serial.println(aceita ? "Sim" : "Nao");
}

void loop() {}

// Aula 33 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
