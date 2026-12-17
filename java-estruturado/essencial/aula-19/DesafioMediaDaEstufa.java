// Desafio: encontre a média de 17, 21 e 28 graus. A solução soma 66 e divide por 3 para obter 22.
public class DesafioMediaDaEstufa {
    public static void main(String[] args) {
        int[] leituras = {17, 21, 28};
        int soma = 0;
        for (int leitura : leituras) {
            soma += leitura;
        }
        // A conversão permite manter uma parte decimal.
        System.out.println((double) soma / leituras.length);
    }
}

// Aula 19 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 17/12/2026
