const alturas = [18, 25, 21];
let maior = alturas[0];
// Atualize o maior valor quando encontrar uma altura superior.
for (const altura of alturas) {
    if (altura > maior) {
        maior = altura;
    }
}
console.log(maior);

// Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
