// Divida 35 pontos entre 5 jogadores. Cada jogador recebe 7 pontos.
int repartir(int pontos, int jogadores) {
    return pontos / jogadores;
}

void setup() {
    Serial.begin(9600);
    Serial.println(repartir(35, 5));
}

void loop() {}

// Aula 30 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/12/2026
