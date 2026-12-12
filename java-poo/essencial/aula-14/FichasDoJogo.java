public class FichasDoJogo {
    private final int contadas;
    private final int esperadas;

    public FichasDoJogo(int contadas, int esperadas) {
        this.contadas = contadas;
        this.esperadas = esperadas;
    }

    // Compare a quantidade contada (5) com a esperada (5). O método devolve o resultado como booleano.
    public boolean estaCompleto() {
        return contadas == esperadas;
    }

    public static void main(String[] args) {
        FichasDoJogo registro = new FichasDoJogo(5, 5);
        System.out.println("Quantidades iguais: " + registro.estaCompleto());
    }
}

// Aula 14 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 12/12/2026
