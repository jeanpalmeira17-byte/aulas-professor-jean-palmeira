void setup() {
    Serial.begin(9600);
    // Exercício: verifique se 6 crachás para 7 participantes indicam uma diferença.
    int contados = 6;
    int esperados = 7;
    // Solução: compare a contagem com a quantidade esperada. O resultado é verdadeiro. Leia 1 no Monitor Serial.
    Serial.println(contados != esperados);
}

void loop() {
    // Confira a saída a 9600 baud.
}

// Aula 15 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
