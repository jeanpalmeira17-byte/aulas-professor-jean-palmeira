public class InscricaoDisponivelOficina {
    private final int vagas;

    InscricaoDisponivelOficina(int vagas) {
        this.vagas = vagas;
    }

    // Exemplo: com 14 anos e 3 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
    boolean aceita(int idade) {
        return idade >= 12 && vagas > 0;
    }

    public static void main(String[] args) {
        InscricaoDisponivelOficina oficina = new InscricaoDisponivelOficina(3);
        System.out.println(oficina.aceita(14));
    }
}

// Aula 33 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
