public class CartaoDeVisita {
    private final String nome;
    private final String cidade;

    public CartaoDeVisita(String nome, String cidade) {
        this.nome = nome;
        this.cidade = cidade;
    }

    // Exercício: deixe o próprio objeto exibir seus dois campos.
    public void exibir() {
        // Solução: use uma chamada de println para cada campo.
        System.out.println("Nome: " + nome);
        System.out.println("Cidade: " + cidade);
    }

    public static void main(String[] args) {
        CartaoDeVisita cartao = new CartaoDeVisita("Rui", "Manaus");
        cartao.exibir();
    }
}

// Aula 2 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/11/2026
