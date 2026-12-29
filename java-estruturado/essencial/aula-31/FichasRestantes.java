public class FichasRestantes {
    // Ao formar grupos de 4 com 26 fichas, sobram 2. O operador % calcula esse resto.
    static int sobra(int fichas, int tamanho) {
        return fichas % tamanho;
    }

    public static void main(String[] args) {
        System.out.println(sobra(26, 4));
    }
}

// Aula 31 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/12/2026
