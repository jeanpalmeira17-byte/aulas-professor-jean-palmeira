public class SaudacaoNoite {
    private final String nome;

    public SaudacaoNoite(String nome) {
        this.nome = nome;
    }

    public void exibir() {
        // Solução: o método usa o nome guardado pelo objeto.
        System.out.println("Boa noite, " + nome + "!");
    }

    public static void main(String[] args) {
        // Exercício: crie uma saudação para Bia e mande o objeto exibi-la.
        SaudacaoNoite saudacao = new SaudacaoNoite("Bia");
        saudacao.exibir();
    }
}

// Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/11/2026
