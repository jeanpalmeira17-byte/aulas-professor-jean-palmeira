public class AcervoDeConsulta {
    private final boolean livroDisponivel;
    private final boolean apostilaDisponivel;

    public AcervoDeConsulta(boolean livroDisponivel, boolean apostilaDisponivel) {
        this.livroDisponivel = livroDisponivel;
        this.apostilaDisponivel = apostilaDisponivel;
    }

    // Solução: o OU lógico é falso quando as duas alternativas são falsas.
    public boolean podeConsultar() {
        return livroDisponivel || apostilaDisponivel;
    }

    public static void main(String[] args) {
        // Exercício: verifique se há material para consulta quando o livro e a apostila estão indisponíveis.
        AcervoDeConsulta acervo = new AcervoDeConsulta(false, false);
        System.out.println("Material disponível: " + acervo.podeConsultar());
    }
}

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
