public class DistribuicaoNosCanteiros {
    private final int mudas;
    private final int canteiros;

    public DistribuicaoNosCanteiros(int mudas, int canteiros) {
        this.mudas = mudas;
        this.canteiros = canteiros;
    }

    // Solução: divida o total pela quantidade de canteiros para obter 3 mudas em cada.
    public int calcularPorCanteiro() {
        return mudas / canteiros;
    }

    public static void main(String[] args) {
        // Exercício: divida 24 mudas igualmente entre 8 canteiros.
        DistribuicaoNosCanteiros plantio = new DistribuicaoNosCanteiros(24, 8);
        System.out.println("Mudas por canteiro: " + plantio.calcularPorCanteiro());
    }
}

// Aula 6 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 04/12/2026
