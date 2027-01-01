public class DesafioSemCredencialFeira {
    private final int ingresso;

    DesafioSemCredencialFeira(int ingresso) {
        this.ingresso = ingresso;
    }

    // Desafio: com convite 0 e ingresso 0, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: não.
    boolean aceita(int convite) {
        return convite == 1 || ingresso == 1;
    }

    public static void main(String[] args) {
        DesafioSemCredencialFeira feira = new DesafioSemCredencialFeira(0);
        System.out.println(feira.aceita(0));
    }
}

// Aula 34 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
