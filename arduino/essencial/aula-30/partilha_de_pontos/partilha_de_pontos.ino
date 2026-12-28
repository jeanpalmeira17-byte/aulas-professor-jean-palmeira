// Divida 24 pontos entre 4 jogadores. Cada jogador recebe 6 pontos.
int repartir(int pontos, int jogadores) {
    return pontos / jogadores;
}

void setup() {
    Serial.begin(9600);
    Serial.println(repartir(24, 4));
}

void loop() {}

// Aula 30 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/12/2026
