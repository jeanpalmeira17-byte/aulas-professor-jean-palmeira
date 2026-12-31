public class DesafioIdadeMinimaOficina {
    private final int vagas;

    DesafioIdadeMinimaOficina(int vagas) {
        this.vagas = vagas;
    }

    // Desafio: com 11 anos e 2 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
    boolean aceita(int idade) {
        return idade >= 12 && vagas > 0;
    }

    public static void main(String[] args) {
        DesafioIdadeMinimaOficina oficina = new DesafioIdadeMinimaOficina(2);
        System.out.println(oficina.aceita(11));
    }
}

// Aula 33 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
