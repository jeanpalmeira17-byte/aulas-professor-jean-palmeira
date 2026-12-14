public class LimitesDeFichas {
    private final int minimo;
    private final int maximo;

    public LimitesDeFichas(int minimo, int maximo) {
        this.minimo = minimo;
        this.maximo = maximo;
    }

    // O método verifica os dois limites guardados pelo objeto.
    public boolean aceita(int fichas) {
        return fichas >= minimo && fichas <= maximo;
    }

    public static void main(String[] args) {
        LimitesDeFichas faixa = new LimitesDeFichas(3, 7);
        System.out.println("Dentro da faixa: " + faixa.aceita(5));
    }
}

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
