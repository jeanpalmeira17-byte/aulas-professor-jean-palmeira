public class PecasDoQuebraCabeca {
    private final int contadas;
    private final int esperadas;

    public PecasDoQuebraCabeca(int contadas, int esperadas) {
        this.contadas = contadas;
        this.esperadas = esperadas;
    }

    // Compare a quantidade contada (7) com a esperada (8). O método devolve o resultado como booleano.
    public boolean estaCompleto() {
        return contadas == esperadas;
    }

    public static void main(String[] args) {
        PecasDoQuebraCabeca registro = new PecasDoQuebraCabeca(7, 8);
        System.out.println("Quantidades iguais: " + registro.estaCompleto());
    }
}

// Aula 14 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 12/12/2026
