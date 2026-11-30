public class NomeCidadeManha {
    private final String nome;
    private final String cidade;

    // O construtor recebe e guarda as duas informações do objeto.
    public NomeCidadeManha(String nome, String cidade) {
        this.nome = nome;
        this.cidade = cidade;
    }

    public void exibir() {
        System.out.println("Olá, " + nome + ", de " + cidade + "!");
    }

    public static void main(String[] args) {
        NomeCidadeManha saudacao = new NomeCidadeManha("Ana", "Recife");
        saudacao.exibir();
    }
}

// Aula 2 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/11/2026
