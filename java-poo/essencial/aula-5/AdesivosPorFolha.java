public class AdesivosPorFolha {
    private final int primeiro;
    private final int segundo;

    public AdesivosPorFolha(int primeiro, int segundo) {
        this.primeiro = primeiro;
        this.segundo = segundo;
    }

    // Variação: calcule quantos adesivos há em 5 folhas com 6 adesivos em cada. Solução: O sinal * multiplica a quantidade de grupos pelo número de itens em cada grupo.
    public int calcular() {
        return primeiro * segundo;
    }

    public static void main(String[] args) {
        AdesivosPorFolha registro = new AdesivosPorFolha(5, 6);
        System.out.println("Total de adesivos: " + registro.calcular());
    }
}

// Aula 5 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 03/12/2026
