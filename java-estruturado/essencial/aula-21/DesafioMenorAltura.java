// Desafio: encontre a menor altura entre 19, 13 e 22 cm. A solução deve mostrar 13.
public class DesafioMenorAltura {
    public static void main(String[] args) {
        int[] alturas = {19, 13, 22};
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
