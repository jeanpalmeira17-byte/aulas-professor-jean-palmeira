public class EntradaComIngresso {
    // Variação: com convite 0 e ingresso 1, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: sim.
    static boolean podeEntrar(int convite, int ingresso) {
        return convite == 1 || ingresso == 1;
    }

    public static void main(String[] args) {
        System.out.println(podeEntrar(0, 1));
    }
}

// Aula 34 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
