import java.util.function.IntUnaryOperator;

public class TemperaturaAjustada {
    public static void main(String[] args) {
        // andThen aplica primeiro o dobro e depois soma uma unidade.
        IntUnaryOperator dobrar = valor -> valor * 2;
        IntUnaryOperator somarUm = valor -> valor + 1;
        System.out.println(dobrar.andThen(somarUm).applyAsInt(4));
    }
}

// Aula 6 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 17/12/2026
