import java.util.Scanner;

public class Xadrez {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        boolean comecaComEspaco = false;

        for (int i = 0; i < n; i++) {

            if (comecaComEspaco) {
                System.out.print(" ");
            }

            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }

            System.out.println();

            comecaComEspaco = !comecaComEspaco;
        }

        scanner.close();
    }
}
