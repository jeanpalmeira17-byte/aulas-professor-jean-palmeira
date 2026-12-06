public class EstoqueNoLimite {
    public static void main(String[] args) {
        int estoque = 6;
        int minimo = 6;
        // Quando há exatamente 6 cadernos, >= é verdadeiro porque inclui a igualdade.
        boolean suficiente = estoque >= minimo;
        System.out.println("Estoque suficiente: " + suficiente);
    }
}

// Aula 8 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 06/12/2026
