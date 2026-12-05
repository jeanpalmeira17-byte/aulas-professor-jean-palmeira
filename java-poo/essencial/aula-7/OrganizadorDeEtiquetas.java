public class OrganizadorDeEtiquetas {
    private final int etiquetas;
    private final int porLote;

    public OrganizadorDeEtiquetas(int etiquetas, int porLote) {
        this.etiquetas = etiquetas;
        this.porLote = porLote;
    }

    // Cada método devolve uma parte do resultado. Use porLote positivo.
    public int lotesCompletos() {
        return etiquetas / porLote;
    }

    public int etiquetasAvulsas() {
        return etiquetas % porLote;
    }

    public static void main(String[] args) {
        OrganizadorDeEtiquetas estoque = new OrganizadorDeEtiquetas(23, 5);
        System.out.println("Lotes completos: " + estoque.lotesCompletos());
        System.out.println("Etiquetas avulsas: " + estoque.etiquetasAvulsas());
    }
}

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 05/12/2026
