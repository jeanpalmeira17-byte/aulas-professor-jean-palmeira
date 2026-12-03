public class BandejasDeMudas {
    private final int bandejas;
    private final int mudasPorBandeja;

    public BandejasDeMudas(int bandejas, int mudasPorBandeja) {
        this.bandejas = bandejas;
        this.mudasPorBandeja = mudasPorBandeja;
    }

    // Solução: multiplique o número de bandejas pela quantidade em cada uma.
    public int calcularTotal() {
        return bandejas * mudasPorBandeja;
    }

    public static void main(String[] args) {
        // Exercício: calcule quantas mudas cabem em 4 bandejas com 6 mudas cada.
        BandejasDeMudas horta = new BandejasDeMudas(4, 6);
        System.out.println("Total de mudas: " + horta.calcularTotal());
    }
}

// Aula 5 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 03/12/2026
