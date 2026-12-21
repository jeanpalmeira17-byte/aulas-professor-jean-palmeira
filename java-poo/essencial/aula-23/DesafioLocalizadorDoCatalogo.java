// Desafio: procure o código 110 na lista 103, 103 e 109. A solução mantém a posição -1, pois o código está ausente.
public class DesafioLocalizadorDoCatalogo {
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
        DesafioLocalizadorDoCatalogo catalogo = new DesafioLocalizadorDoCatalogo();
        System.out.println(catalogo.localizar(110));
    }
}

// Aula 23 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
