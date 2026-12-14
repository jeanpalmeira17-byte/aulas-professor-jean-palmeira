public class ConferenciaDaFaixa {
    private final int minimo;
    private final int maximo;

    public ConferenciaDaFaixa(int minimo, int maximo) {
        this.minimo = minimo;
        this.maximo = maximo;
    }

    // A quantidade deve atender a ambos os limites.
    public boolean contem(int fichas) {
        return fichas >= minimo && fichas <= maximo;
    }

    public static void main(String[] args) {
        // Exercício: verifique se 8 fichas cabem na faixa de 3 a 7. Solução: confira os dois limites. O limite superior falha.
        ConferenciaDaFaixa faixa = new ConferenciaDaFaixa(3, 7);
        System.out.println("Dentro da faixa: " + faixa.contem(8));
    }
}

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
