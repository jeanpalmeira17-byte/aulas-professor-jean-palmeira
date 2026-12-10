// Exercício: verifique se há material para consulta quando o livro e a apostila estão indisponíveis.
const livroDisponivel = false;
const apostilaDisponivel = false;

// Solução: o OU lógico é falso quando as duas alternativas são falsas.
const podeConsultar = livroDisponivel || apostilaDisponivel;
console.log("Material disponível:", podeConsultar);

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
