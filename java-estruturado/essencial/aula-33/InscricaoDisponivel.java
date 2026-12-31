public class InscricaoDisponivel {
    // Exemplo: com 14 anos e 3 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
    static boolean podeInscrever(int idade, int vagas) {
        return idade >= 12 && vagas > 0;
    }

    public static void main(String[] args) {
        System.out.println(podeInscrever(14, 3));
    }
}

// Aula 33 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
