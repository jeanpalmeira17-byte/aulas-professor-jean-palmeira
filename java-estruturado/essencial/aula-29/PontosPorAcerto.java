public class PontosPorAcerto {
    // O método recebe a quantidade de acertos e o valor unitário.
    static int pontuar(int acertos, int valor) {
        return acertos * valor;
    }

    public static void main(String[] args) {
        System.out.println(pontuar(4, 3));
    }
}

// Aula 29 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 27/12/2026
