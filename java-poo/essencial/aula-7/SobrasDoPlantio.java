public class SobrasDoPlantio {
    private final int sementes;
    private final int porVaso;

    public SobrasDoPlantio(int sementes, int porVaso) {
        this.sementes = sementes;
        this.porVaso = porVaso;
    }

    // O método devolve o resto. Use um valor positivo em porVaso.
    public int calcularSobras() {
        return sementes % porVaso;
    }

    public static void main(String[] args) {
        SobrasDoPlantio plantio = new SobrasDoPlantio(14, 4);
        System.out.println("Sementes que sobram: " + plantio.calcularSobras());
    }
}

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 05/12/2026
