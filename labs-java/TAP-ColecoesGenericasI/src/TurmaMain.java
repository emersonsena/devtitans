public class TurmaMain {
    public static void main(String[] args) {
        Turma turma1 = new Turma("POO", 2023, 1, new Professor("Doutor", "João Silva", 12345));
        Aluno aluno1 = new Aluno("Maria", 1001, 2000);
        Aluno aluno2 = new Aluno("José", 1002, 1999);
        turma1.addAluno(aluno1);
        turma1.addAluno(aluno2);
        System.out.println(turma1.getDescricao());
    }
}
