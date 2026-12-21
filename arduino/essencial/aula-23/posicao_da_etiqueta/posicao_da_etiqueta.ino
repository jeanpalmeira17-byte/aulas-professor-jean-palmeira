void setup() {
    Serial.begin(9600);
    int codigos[] = {101, 103, 109};
    int posicao = -1;
    // A busca termina quando o código fictício é localizado.
    for (int i = 0; i < 3; i++) {
        if (codigos[i] == 103) {
            posicao = i;
            break;
        }
    }
    Serial.println(posicao);
}

void loop() {}

// Aula 23 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
