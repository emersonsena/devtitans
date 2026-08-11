import java.util.Calendar;

public class Aluno {
    String nome;
    int matricula;
    int anoNascimento;

    Aluno() {
        nome = "";
        matricula = 0;
        anoNascimento = 0;
    }

    public Aluno(String nome, int matricula, int anoNascimento) {
        this.nome = nome;
        this.matricula = matricula;
        this.anoNascimento = anoNascimento;
    }

    public int getIdade() {
        int ano = Calendar.getInstance().get(Calendar.YEAR);
        return ano - anoNascimento;
    }

    public String getDescricao() {
        return nome + " (mat= " + matricula + ", idade=" + getIdade() + ")";
    }
}
