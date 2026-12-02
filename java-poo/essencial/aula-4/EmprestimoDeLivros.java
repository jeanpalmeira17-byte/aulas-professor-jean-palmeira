public class EmprestimoDeLivros {
    private final int quantidadeInicial;
    private final int emprestados;

    public EmprestimoDeLivros(int quantidadeInicial, int emprestados) {
        this.quantidadeInicial = quantidadeInicial;
        this.emprestados = emprestados;
    }

    // O método calcula o saldo com as quantidades deste objeto.
    public int calcularRestantes() {
        return quantidadeInicial - emprestados;
    }

    public static void main(String[] args) {
        EmprestimoDeLivros estante = new EmprestimoDeLivros(8, 3);
        System.out.println("Livros restantes: " + estante.calcularRestantes());
    }
}

// Aula 4 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 02/12/2026
