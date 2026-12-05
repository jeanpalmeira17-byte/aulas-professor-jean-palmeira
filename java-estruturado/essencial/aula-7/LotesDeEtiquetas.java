public class LotesDeEtiquetas {
    public static void main(String[] args) {
        int etiquetas = 23;
        int porLote = 5;
        // A divisão inteira conta lotes completos. O resto conta etiquetas avulsas.
        System.out.println("Lotes completos: " + (etiquetas / porLote));
        System.out.println("Etiquetas avulsas: " + (etiquetas % porLote));
    }
}

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 05/12/2026
