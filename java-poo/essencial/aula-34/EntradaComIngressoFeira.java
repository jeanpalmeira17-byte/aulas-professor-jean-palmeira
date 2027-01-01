public class EntradaComIngressoFeira {
    private final int ingresso;

    EntradaComIngressoFeira(int ingresso) {
        this.ingresso = ingresso;
    }

    // Variação: com convite 0 e ingresso 1, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: sim.
    boolean aceita(int convite) {
        return convite == 1 || ingresso == 1;
    }

    public static void main(String[] args) {
        EntradaComIngressoFeira feira = new EntradaComIngressoFeira(1);
        System.out.println(feira.aceita(0));
    }
}

// Aula 34 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
