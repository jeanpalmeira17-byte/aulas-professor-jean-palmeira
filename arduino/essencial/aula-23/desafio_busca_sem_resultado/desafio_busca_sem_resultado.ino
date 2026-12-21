// Desafio: procure o código 110 na lista 103, 103 e 109. A solução mantém a posição -1, pois o código está ausente.
void setup() {
    Serial.begin(9600);
    int codigos[] = {103, 103, 109};
    int posicao = -1;
    // A busca termina quando o código fictício é localizado.
    for (int i = 0; i < 3; i++) {
        if (codigos[i] == 110) {
            posicao = i;
            break;
        }
    }
    Serial.println(posicao);
}

void loop() {}

// Aula 23 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
