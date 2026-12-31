public class TurmaLotadaOficina {
    private final int vagas;

    TurmaLotadaOficina(int vagas) {
        this.vagas = vagas;
    }

    // Variação: com 12 anos e 0 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
    boolean aceita(int idade) {
        return idade >= 12 && vagas > 0;
    }

    public static void main(String[] args) {
        TurmaLotadaOficina oficina = new TurmaLotadaOficina(0);
        System.out.println(oficina.aceita(12));
    }
}

// Aula 33 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
