import java.util.Scanner;
import java.util.ArrayList;
import java.util.Locale;

public class PorcentagemAcerto {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> respostas = new ArrayList<>();
        ArrayList<Integer> gabarito = new ArrayList<>();

        while (scanner.hasNextInt()) {
            int valor = scanner.nextInt();
            if (valor == -1) {
                break;
            }
            respostas.add(valor);
        }

        while (scanner.hasNextInt()) {
            int valor = scanner.nextInt();
            if (valor == -1) {
                break;
            }
            gabarito.add(valor);
        }

        scanner.close();

        double porcentagem = calcularPorcentagem(respostas, gabarito);

        System.out.printf("%.2f\n", porcentagem);
    }

    private static double calcularPorcentagem(ArrayList<Integer> respostas, ArrayList<Integer> gabarito) {
        int acertos = 0;
        int total = respostas.size();

        for (int i = 0; i < total; i++) {
            if (respostas.get(i).equals(gabarito.get(i))) {
                acertos++;
            }
        }

        return ((double) acertos / total) * 100.0;
    }
}
