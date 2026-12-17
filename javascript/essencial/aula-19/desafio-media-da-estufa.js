// Desafio: encontre a média de 17, 21 e 28 graus. A solução soma 66 e divide por 3 para obter 22.
const leituras = [17, 21, 28];
let soma = 0;
for (const leitura of leituras) {
    soma += leitura;
}
// length informa quantas leituras foram somadas.
console.log(soma / leituras.length);

// Aula 19 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 17/12/2026
