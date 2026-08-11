import java.util.Locale;
import java.util.Scanner;

public class Desconto {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double valorOriginal = scanner.nextDouble();

        double valorFinal = calcularValorComDesconto(valorOriginal);

        System.out.printf("%.2f\n", valorFinal);

        scanner.close();
    }

    private static double calcularValorComDesconto(double valor) {
        var desconto = 0.95;
        var valorMinimoParaDesconto = 200.0;
        if (valor >= valorMinimoParaDesconto) {
            return valor * desconto;
        }
        return valor;
    }
}
