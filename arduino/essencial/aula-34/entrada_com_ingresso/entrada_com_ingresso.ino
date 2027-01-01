void setup() {
    Serial.begin(9600);
    // Variação: com convite 0 e ingresso 1, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: sim.
    int convite = 0;
    int ingresso = 1;
    bool aceita = convite == 1 || ingresso == 1;
    Serial.println(aceita ? "Sim" : "Nao");
}

void loop() {}

// Aula 34 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
