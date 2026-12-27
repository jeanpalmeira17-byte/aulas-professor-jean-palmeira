public class RegraDePontuacao {
    private final int valor;

    // O construtor define o valor de cada acerto para este objeto.
    RegraDePontuacao(int valor) {
        this.valor = valor;
    }

    int pontuar(int acertos) {
        return acertos * valor;
    }

    public static void main(String[] args) {
        RegraDePontuacao regra = new RegraDePontuacao(3);
        System.out.println(regra.pontuar(4));
    }
}

// Aula 29 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 27/12/2026
