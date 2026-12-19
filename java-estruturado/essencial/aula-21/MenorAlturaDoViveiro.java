public class MenorAlturaDoViveiro {
    public static void main(String[] args) {
        int[] alturas = {18, 25, 21};
        int menor = alturas[0];
        // A comparação mantém o menor valor já encontrado.
        for (int altura : alturas) {
            if (altura < menor) {
                menor = altura;
            }
        }
        System.out.println(menor);
    }
}

// Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
