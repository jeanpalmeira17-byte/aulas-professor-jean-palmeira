public class DistribuicaoDeSementes {
    private final int sementes;
    private final int vasos;

    public DistribuicaoDeSementes(int sementes, int vasos) {
        this.sementes = sementes;
        this.vasos = vasos;
    }

    // O método divide as quantidades que este objeto guarda. Use vasos maior que zero.
    public int calcularPorVaso() {
        return sementes / vasos;
    }

    public static void main(String[] args) {
        DistribuicaoDeSementes plantio = new DistribuicaoDeSementes(12, 3);
        System.out.println("Sementes por vaso: " + plantio.calcularPorVaso());
    }
}

// Aula 6 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 04/12/2026
