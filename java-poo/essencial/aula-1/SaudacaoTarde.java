public class SaudacaoTarde {
    private final String nome;

    public SaudacaoTarde(String nome) {
        this.nome = nome;
    }

    // O objeto monta a mensagem e devolve o texto com return.
    public String mensagem() {
        return "Boa tarde, " + nome + "!";
    }

    public static void main(String[] args) {
        SaudacaoTarde saudacao = new SaudacaoTarde("Lia");
        System.out.println(saudacao.mensagem());
    }
}

// Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/11/2026
