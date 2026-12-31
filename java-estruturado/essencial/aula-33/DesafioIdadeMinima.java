public class DesafioIdadeMinima {
    // Desafio: com 11 anos e 2 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
    static boolean podeInscrever(int idade, int vagas) {
        return idade >= 12 && vagas > 0;
    }

    public static void main(String[] args) {
        System.out.println(podeInscrever(11, 2));
    }
}

// Aula 33 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
