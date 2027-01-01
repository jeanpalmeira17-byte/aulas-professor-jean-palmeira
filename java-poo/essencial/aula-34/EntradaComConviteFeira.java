public class EntradaComConviteFeira {
    private final int ingresso;

    EntradaComConviteFeira(int ingresso) {
        this.ingresso = ingresso;
    }

    // Exemplo: com convite 1 e ingresso 0, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: sim.
    boolean aceita(int convite) {
        return convite == 1 || ingresso == 1;
    }

    public static void main(String[] args) {
        EntradaComConviteFeira feira = new EntradaComConviteFeira(0);
        System.out.println(feira.aceita(1));
    }
}

// Aula 34 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
