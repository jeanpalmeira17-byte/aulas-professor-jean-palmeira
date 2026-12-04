public class EnvaseDeSementes {
    private final int sementes;
    private final int porSaquinho;

    public EnvaseDeSementes(int sementes, int porSaquinho) {
        this.sementes = sementes;
        this.porSaquinho = porSaquinho;
    }

    // Dado o tamanho de cada grupo, o método devolve a quantidade de grupos.
    public int calcularSaquinhos() {
        return sementes / porSaquinho;
    }

    public static void main(String[] args) {
        EnvaseDeSementes envase = new EnvaseDeSementes(18, 6);
        System.out.println("Saquinhos completos: " + envase.calcularSaquinhos());
    }
}

// Aula 6 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 04/12/2026
