const etiquetas = 23;
const porLote = 5;
// Subtraia o resto antes de dividir para obter somente lotes completos.
const sobras = etiquetas % porLote;
const completos = (etiquetas - sobras) / porLote;
console.log("Lotes completos:", completos);
console.log("Etiquetas avulsas:", sobras);

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 05/12/2026
