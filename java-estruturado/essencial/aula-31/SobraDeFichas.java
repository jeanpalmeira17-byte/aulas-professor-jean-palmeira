public class SobraDeFichas {
    // Ao formar grupos de 5 com 38 fichas, sobram 3. O operador % calcula esse resto.
    static int sobra(int fichas, int tamanho) {
        return fichas % tamanho;
    }

    public static void main(String[] args) {
        System.out.println(sobra(38, 5));
    }
}

// Aula 31 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/12/2026
