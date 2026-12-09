public class EquipamentoPendente {
    public static void main(String[] args) {
        boolean projetorDisponivel = true;
        boolean caboConectado = false;

        // O projetor está disponível, mas falta o cabo. Com apenas uma condição verdadeira, o resultado é falso.
        boolean pronto = projetorDisponivel && caboConectado;
        System.out.println("Equipamento pronto: " + pronto);
    }
}

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
