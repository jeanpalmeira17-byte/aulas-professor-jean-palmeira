public class MesaReservada {
    public static void main(String[] args) {
        boolean reservada = true;
        // A mesa está reservada. Negar verdadeiro produz falso, então a mesa não está disponível.
        boolean disponivel = !reservada;
        System.out.println("Mesa disponível: " + disponivel);
    }
}

// Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 11/12/2026
