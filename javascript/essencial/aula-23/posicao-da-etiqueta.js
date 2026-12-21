const codigos = [101, 103, 109];
let posicao = -1;
// Pare ao encontrar a primeira posição correspondente.
for (let indice = 0; indice < codigos.length; indice++) {
    if (codigos[indice] === 103) {
        posicao = indice;
        break;
    }
}
console.log(posicao);

// Aula 23 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
