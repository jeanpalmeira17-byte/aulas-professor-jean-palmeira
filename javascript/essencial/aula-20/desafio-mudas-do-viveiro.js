// Desafio: conte as mudas de 12, 25 e 31 cm com altura de pelo menos 25 cm. A solução deve mostrar 2.
const alturas = [12, 25, 31];
let quantidade = 0;
// Incremente o contador apenas quando a altura atingir o limite.
for (const altura of alturas) {
    if (altura >= 25) {
        quantidade++;
    }
}
console.log(quantidade);

// Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
