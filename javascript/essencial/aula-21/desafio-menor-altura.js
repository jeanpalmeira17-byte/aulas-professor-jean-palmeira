// Desafio: encontre a menor altura entre 19, 13 e 22 cm. A solução deve mostrar 13.
const alturas = [19, 13, 22];
let menor = alturas[0];
// Atualize o menor valor quando encontrar uma altura inferior.
for (const altura of alturas) {
    if (altura < menor) {
        menor = altura;
    }
}
console.log(menor);

// Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
