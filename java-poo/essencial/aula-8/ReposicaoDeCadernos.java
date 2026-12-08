public class ReposicaoDeCadernos {
    private final int quantidade;
    private final int meta;

    public ReposicaoDeCadernos(int quantidade, int meta) {
        this.quantidade = quantidade;
        this.meta = meta;
    }

    // Exercício: confira se 5 cadernos atingem a meta de 6. Solução: Use >= para incluir a igualdade.
    public void exibir() {
        System.out.println(quantidade >= meta);
    }

    public static void main(String[] args) {
        ReposicaoDeCadernos registro = new ReposicaoDeCadernos(5, 6);
        registro.exibir();
    }
}

// Aula 8 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 08/12/2026
