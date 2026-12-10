public class RetiradaOuEntrega {
    public static void main(String[] args) {
        boolean retirada = true;
        boolean entrega = true;
        // O OU lógico também é verdadeiro quando as duas opções estão disponíveis.
        boolean disponivel = retirada || entrega;
        System.out.println("Há uma opção disponível: " + disponivel);
    }
}

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
