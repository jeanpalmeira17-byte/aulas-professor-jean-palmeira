const alturas = [18, 25, 21];
let menor = alturas[0];
// Atualize o menor valor quando encontrar uma altura inferior.
for (const altura of alturas) {
    if (altura < menor) {
        menor = altura;
    }
}
console.log(menor);

// Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
