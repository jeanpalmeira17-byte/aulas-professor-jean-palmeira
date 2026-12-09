void setup() {
    Serial.begin(9600);
    // Exercício: uma caixa só pode sair quando está lacrada e etiquetada.
    bool lacrada = false;
    bool etiquetada = true;
    // Solução: combine os requisitos com o operador lógico E. Se um for falso, a saída fica pendente. Veja 0 no Monitor Serial a 9600 baud.
    Serial.print("Caixa pronta (1 = sim, 0 = nao): ");
    Serial.println(lacrada && etiquetada);
}

void loop() {
    // A mensagem é exibida apenas quando a placa inicia.
}

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
