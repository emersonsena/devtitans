import java.util.Scanner;

public class IdadeUfam {
    private static final int ANO_FUNDACAO = 1909;

    private void calcularTempo(int anoAtual) {
        int idadeUfam = anoAtual - ANO_FUNDACAO;
        System.out.println("A UFAM tem " + idadeUfam + " anos de fundacao");
    }

    public void idadeUfam(int anoAtual) {
        calcularTempo(anoAtual);
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int anoLido = teclado.nextInt();

        IdadeUfam idade = new IdadeUfam();

        idade.idadeUfam(anoLido);

        teclado.close();
    }
}