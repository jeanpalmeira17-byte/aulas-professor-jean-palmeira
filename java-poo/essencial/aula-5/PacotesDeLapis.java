public class PacotesDeLapis {
    private final int primeiro;
    private final int segundo;

    public PacotesDeLapis(int primeiro, int segundo) {
        this.primeiro = primeiro;
        this.segundo = segundo;
    }

    // Calcule quantos lápis há em 3 pacotes com 4 lápis em cada. Solução: O sinal * multiplica a quantidade de grupos pelo número de itens em cada grupo.
    public int calcular() {
        return primeiro * segundo;
    }

    public static void main(String[] args) {
        PacotesDeLapis registro = new PacotesDeLapis(3, 4);
        System.out.println("Total de lápis: " + registro.calcular());
    }
}

// Aula 5 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 03/12/2026
