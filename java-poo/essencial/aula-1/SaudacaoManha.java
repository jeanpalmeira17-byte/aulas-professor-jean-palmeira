public class SaudacaoManha {
    // Cada objeto guarda o nome recebido pelo construtor.
    private final String nome;

    public SaudacaoManha(String nome) {
        this.nome = nome;
    }

    public void exibir() {
        System.out.println("Olá, " + nome + "!");
    }

    public static void main(String[] args) {
        SaudacaoManha saudacao = new SaudacaoManha("Ana");
        saudacao.exibir();
    }
}

// Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/11/2026
