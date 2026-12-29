public class FichasRestantesGrupo {
    private final int tamanho;

    FichasRestantesGrupo(int tamanho) {
        this.tamanho = tamanho;
    }

    // O objeto guarda o tamanho do grupo. % devolve as fichas avulsas.
    int sobra(int fichas) {
        return fichas % tamanho;
    }

    public static void main(String[] args) {
        FichasRestantesGrupo grupo = new FichasRestantesGrupo(4);
        System.out.println(grupo.sobra(26));
    }
}

// Aula 31 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/12/2026
