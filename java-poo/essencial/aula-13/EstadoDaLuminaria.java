public class EstadoDaLuminaria {
    private final boolean ligada;

    public EstadoDaLuminaria(boolean ligada) {
        this.ligada = ligada;
    }

    // Exercício: descubra se uma luminária desligada precisa ser ligada. Solução: inverta o estado atual.
    public boolean precisaLigar() {
        return !ligada;
    }

    public static void main(String[] args) {
        EstadoDaLuminaria luminaria = new EstadoDaLuminaria(false);
        System.out.println("Precisa ligar: " + luminaria.precisaLigar());
    }
}

// Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 11/12/2026
