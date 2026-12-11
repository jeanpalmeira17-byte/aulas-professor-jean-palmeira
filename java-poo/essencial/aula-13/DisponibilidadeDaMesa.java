public class DisponibilidadeDaMesa {
    private final boolean reservada;

    public DisponibilidadeDaMesa(boolean reservada) {
        this.reservada = reservada;
    }

    // A mesa está reservada. Negar verdadeiro produz falso, então a mesa não está disponível.
    public boolean estaDisponivel() {
        return !reservada;
    }

    public static void main(String[] args) {
        DisponibilidadeDaMesa mesa = new DisponibilidadeDaMesa(true);
        System.out.println("Mesa disponível: " + mesa.estaDisponivel());
    }
}

// Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 11/12/2026
