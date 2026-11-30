void setup() {
    Serial.begin(9600);
    const char nome[] = "Lia";
    const char cidade[] = "Belém";

    // println encerra a primeira linha para a cidade aparecer na linha seguinte.
    Serial.print("Boa tarde, ");
    Serial.print(nome);
    Serial.println('!');
    Serial.print("Cidade: ");
    Serial.println(cidade);
}

void loop() {
    // Abra o Monitor Serial a 9600 baud para observar as duas linhas.
}

// Aula 2 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/11/2026
