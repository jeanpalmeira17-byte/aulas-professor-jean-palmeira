public class TotalDaEstante {
    private final int superior;
    private final int inferior;

    public TotalDaEstante(int superior, int inferior) {
        this.superior = superior;
        this.inferior = inferior;
    }

    // Este método devolve a soma das duas quantidades da estante.
    public int total() {
        return superior + inferior;
    }

    public static void main(String[] args) {
        TotalDaEstante estante = new TotalDaEstante(3, 2);
        System.out.println("Total de livros: " + estante.total());
    }
}

// Aula 3 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/12/2026
