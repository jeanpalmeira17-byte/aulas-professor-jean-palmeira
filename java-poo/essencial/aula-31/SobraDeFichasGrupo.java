public class SobraDeFichasGrupo {
    private final int tamanho;

    SobraDeFichasGrupo(int tamanho) {
        this.tamanho = tamanho;
    }

    // O objeto guarda o tamanho do grupo. % devolve as fichas avulsas.
    int sobra(int fichas) {
        return fichas % tamanho;
    }

    public static void main(String[] args) {
        SobraDeFichasGrupo grupo = new SobraDeFichasGrupo(5);
        System.out.println(grupo.sobra(38));
    }
}

// Aula 31 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/12/2026
