public class ConsultaSemMaterial {
    public static void main(String[] args) {
        // Exercício: verifique se há material para consulta quando o livro e a apostila estão indisponíveis.
        boolean livroDisponivel = false;
        boolean apostilaDisponivel = false;

        // Solução: o OU lógico é falso quando as duas alternativas são falsas.
        boolean podeConsultar = livroDisponivel || apostilaDisponivel;
        System.out.println("Material disponível: " + podeConsultar);
    }
}

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
