public class MaiorAlturaDoViveiro {
    public static void main(String[] args) {
        int[] alturas = {18, 25, 21};
        int maior = alturas[0];
        // A comparação mantém o maior valor já encontrado.
        for (int altura : alturas) {
            if (altura > maior) {
                maior = altura;
            }
        }
        System.out.println(maior);
    }
}

// Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
