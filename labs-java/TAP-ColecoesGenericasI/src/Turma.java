import java.util.ArrayList;

public class Turma {
    String disciplina;
    int ano;
    int semestre;
    Professor professor;
    ArrayList<Aluno> alunos;

    Turma() {
        disciplina = "";
        ano = 0;
        semestre = 0;
        professor = new Professor();
        alunos = new ArrayList<Aluno>();
    }

    public Turma(String disciplina, int ano, int semestre, Professor professor) {
        this.disciplina = disciplina;
        this.ano = ano;
        this.semestre = semestre;
        this.professor = professor;
        alunos = new ArrayList<Aluno>();
    }

    public void addAluno(Aluno aluno) {
        if (getAluno(aluno.matricula) == null) {
            alunos.add(aluno);
        } else {
            System.out.println("Aluno já cadastrado na turma.");
        }
    }

    public Aluno getAluno(int matricula) {
        for (Aluno aluno : alunos) {
            if (aluno.matricula == matricula) {
                return aluno;
            }
        }
        return null;
    }

    public double getMediaIdade() {
        if (alunos.size() == 0) {
            return 0.0;
        }
        int soma = 0;
        for (Aluno aluno : alunos) {
            soma += aluno.getIdade();
        }

        var media = (double) soma / alunos.size();

        return media;
    }

    public String getDescricao() {
        String cabecalho = "Turma " + disciplina + " - " + ano + "/" + semestre + " (" + professor.getDescricao()
                + "):\n";

        String corpoAlunos = java.util.stream.IntStream.range(0, alunos.size())
                .mapToObj(i -> "  - Aluno " + (i + 1) + ": " + alunos.get(i).getDescricao())
                .collect(java.util.stream.Collectors.joining("\n"));

        return cabecalho + corpoAlunos;
    }
}
