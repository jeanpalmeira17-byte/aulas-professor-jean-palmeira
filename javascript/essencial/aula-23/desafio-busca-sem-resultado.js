// Desafio: procure o código 110 na lista 103, 103 e 109. A solução mantém a posição -1, pois o código está ausente.
const codigos = [103, 103, 109];
let posicao = -1;
// Pare ao encontrar a primeira posição correspondente.
for (let indice = 0; indice < codigos.length; indice++) {
    if (codigos[indice] === 110) {
        posicao = indice;
        break;
    }
}
console.log(posicao);

// Aula 23 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
