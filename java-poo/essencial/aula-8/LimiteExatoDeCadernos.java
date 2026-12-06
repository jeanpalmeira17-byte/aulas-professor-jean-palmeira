public class LimiteExatoDeCadernos {
    private final int disponiveis;
    private final int minimo;

    public LimiteExatoDeCadernos(int disponiveis, int minimo) {
        this.disponiveis = disponiveis;
        this.minimo = minimo;
    }

    // Quando há exatamente 6 cadernos, >= é verdadeiro porque inclui a igualdade.
    public boolean atingiuMinimo() {
        return disponiveis >= minimo;
    }

    public static void main(String[] args) {
        LimiteExatoDeCadernos estoque = new LimiteExatoDeCadernos(6, 6);
        System.out.println("Estoque suficiente: " + estoque.atingiuMinimo());
    }
}

// Aula 8 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 06/12/2026
