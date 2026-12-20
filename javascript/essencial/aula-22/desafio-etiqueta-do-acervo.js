// Desafio: procure o código 109 no catálogo. A solução deve indicar que ele existe.
const codigos = [101, 103, 109];
let encontrado = false;
// A flag muda para true quando o código procurado aparece.
for (const codigo of codigos) {
    if (codigo === 109) {
        encontrado = true;
    }
}
console.log(encontrado);

// Aula 22 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 20/12/2026
