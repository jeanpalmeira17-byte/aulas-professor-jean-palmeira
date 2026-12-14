const fichas = 5;
const minimo = 3;
const maximo = 7;

// Para ficar na faixa de 3 a 7, o valor precisa atender aos dois limites, incluindo as pontas.
const naFaixa = fichas >= minimo && fichas <= maximo;
console.log("Dentro da faixa:", naFaixa);

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
