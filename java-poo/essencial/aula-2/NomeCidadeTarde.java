public class NomeCidadeTarde {
    private final String nome;
    private final String cidade;

    public NomeCidadeTarde(String nome, String cidade) {
        this.nome = nome;
        this.cidade = cidade;
    }

    // O método devolve a frase montada com os dados do objeto.
    public String montarMensagem() {
        return "Boa tarde, " + nome + "! Como vai em " + cidade + "?";
    }

    public static void main(String[] args) {
        NomeCidadeTarde saudacao = new NomeCidadeTarde("Lia", "Belém");
        System.out.println(saudacao.montarMensagem());
    }
}

// Aula 2 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/11/2026
