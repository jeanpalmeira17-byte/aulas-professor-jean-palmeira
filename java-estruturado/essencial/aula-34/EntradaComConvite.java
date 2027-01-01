public class EntradaComConvite {
    // Exemplo: com convite 1 e ingresso 0, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: sim.
    static boolean podeEntrar(int convite, int ingresso) {
        return convite == 1 || ingresso == 1;
    }

    public static void main(String[] args) {
        System.out.println(podeEntrar(1, 0));
    }
}

// Aula 34 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
