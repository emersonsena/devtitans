import java.util.ArrayList;

public class Turma {
    String nome;
    String professor;
    int numAlunos;
    boolean acessivel;
    ArrayList<Integer> horarios;

    static final String[] DIAS = { "segunda", "terça", "quarta", "quinta", "sexta" };
    static final int[] HORAS = { 8, 10, 12, 14, 16, 18, 20 };

    Turma() {
        this.nome = "";
        this.professor = "";
        this.numAlunos = 0;
        this.acessivel = false;
        this.horarios = new ArrayList<>();
    }

    Turma(String nome, String professor, int numAlunos, boolean acessivel) {
        this.nome = nome;
        this.professor = professor;
        this.numAlunos = numAlunos;
        this.acessivel = acessivel;
        this.horarios = new ArrayList<>();
    }

    void addHorario(int horario) {
        this.horarios.add(horario);
    }

    public String getHorariosString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < horarios.size(); i++) {
            int codigo = horarios.get(i);

            int indice = codigo - 1;
            int indiceDia = indice / 7;
            int indiceHora = indice % 7;

            sb.append(DIAS[indiceDia]).append(" ").append(HORAS[indiceHora]).append("hs");

            if (i < horarios.size() - 1) {
                sb.append(", ");
            }
        }

        return sb.toString();
    }

    public String getDescricao() {
        StringBuilder sb = new StringBuilder();

        sb.append("Turma: ").append(nome).append("\n");
        sb.append("Professor: ").append(professor).append("\n");
        sb.append("Número de Alunos: ").append(numAlunos).append("\n");
        sb.append("Horário: ").append(getHorariosString()).append("\n");
        sb.append("Acessível: ").append(acessivel ? "sim" : "não");

        return sb.toString();
    }
}
