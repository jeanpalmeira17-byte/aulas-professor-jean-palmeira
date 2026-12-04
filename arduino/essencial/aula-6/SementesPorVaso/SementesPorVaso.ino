void setup() {
    Serial.begin(9600);
    int sementes = 12;
    int vasos = 3;

    // Calcule o quociente inteiro e confira 4 no Monitor Serial a 9600 baud.
    int porVaso = sementes / vasos;
    Serial.print("Sementes por vaso: ");
    Serial.println(porVaso);
}

void loop() {
    // O resultado aparece apenas na inicialização.
}

// Aula 6 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 04/12/2026
