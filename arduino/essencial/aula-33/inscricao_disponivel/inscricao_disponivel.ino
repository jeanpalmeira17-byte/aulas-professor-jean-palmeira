void setup() {
    Serial.begin(9600);
    // Exemplo: com 14 anos e 3 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
    int idade = 14;
    int vagas = 3;
    bool aceita = idade >= 12 && vagas > 0;
    Serial.println(aceita ? "Sim" : "Nao");
}

void loop() {}

// Aula 33 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
