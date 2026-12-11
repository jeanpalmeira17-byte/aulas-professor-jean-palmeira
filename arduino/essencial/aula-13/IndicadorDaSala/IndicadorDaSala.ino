void setup() {
    Serial.begin(9600);
    bool ocupada = false;

    // Use ! para inverter o valor simulado. Veja 1 no Monitor Serial a 9600 baud.
    bool livre = !ocupada;
    Serial.print("Sala livre (1 = sim, 0 = nao): ");
    Serial.println(livre);
}

void loop() {
    // O indicador é exibido uma vez ao ligar ou reiniciar a placa.
}

// Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 11/12/2026
