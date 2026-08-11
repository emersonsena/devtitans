public class Coelho {
    private String[] linhasDoDesenho = {
            "(\\ (\\",
            "(='.')",
            "((^)(^)"
    };

    private void imprimirLinhas() {
        for (String linha : linhasDoDesenho) {
            System.out.println(linha);
        }
    }

    public void desenhar() {
        imprimirLinhas();
    }

    public static void main(String[] args) {
        Coelho meuCoelho = new Coelho();
        meuCoelho.desenhar();
    }
}