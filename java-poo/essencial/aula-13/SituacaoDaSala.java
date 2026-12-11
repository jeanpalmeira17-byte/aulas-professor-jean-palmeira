public class SituacaoDaSala {
    private final boolean ocupada;

    public SituacaoDaSala(boolean ocupada) {
        this.ocupada = ocupada;
    }

    // A sala está livre exatamente quando não está ocupada.
    public boolean estaLivre() {
        return !ocupada;
    }

    public static void main(String[] args) {
        SituacaoDaSala sala = new SituacaoDaSala(false);
        System.out.println("Sala livre: " + sala.estaLivre());
    }
}

// Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 11/12/2026
