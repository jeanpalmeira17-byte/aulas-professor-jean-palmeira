public class LocalizadorDeEtiquetasRepetidas {
    private final int[] codigos = {103, 103, 109};

    // O retorno imediato encerra o método assim que encontra o código.
    int localizar(int procurado) {
        for (int i = 0; i < codigos.length; i++) {
            if (codigos[i] == procurado) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        LocalizadorDeEtiquetasRepetidas catalogo = new LocalizadorDeEtiquetasRepetidas();
        System.out.println(catalogo.localizar(103));
    }
}

// Aula 23 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
