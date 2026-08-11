import java.util.Locale;
import java.util.Scanner;

public class ContaEnergia {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scan = new Scanner(System.in);

        if (scan.hasNextDouble()) {
            double consumo = scan.nextDouble();
            char tipo = scan.next().charAt(0);

            double precoFinal = calcularPreco(consumo, tipo);

            System.out.printf("%.2f\n", precoFinal);
        } else {
            System.out.println("-1.00");
        }

        scan.close();
    }

    private static double calcularPreco(double consumo, char tipo) {
        if (consumo < 0) {
            return -1.00;
        }

        switch (Character.toUpperCase(tipo)) {
            case 'R':
                return (consumo <= 500) ? (consumo * 0.40) : (consumo * 0.65);
            case 'C':
                return (consumo <= 1000) ? (consumo * 0.55) : (consumo * 0.60);
            case 'I':
                return (consumo <= 5000) ? (consumo * 0.55) : (consumo * 0.60);
            default:
                return -1.00;
        }
    }
}
