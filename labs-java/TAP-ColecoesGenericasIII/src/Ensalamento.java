import java.util.ArrayList;

public class Ensalamento {

    ArrayList<Sala> salas;
    ArrayList<Turma> turmas;
    ArrayList<TurmaEmSala> ensalamento;

    public Ensalamento() {
        this.salas = new ArrayList<>();
        this.turmas = new ArrayList<>();
        this.ensalamento = new ArrayList<>();
    }

    public void addSala(Sala sala) {
        salas.add(sala);
    }

    public void addTurma(Turma turma) {
        turmas.add(turma);
    }

    public Sala getSala(Turma turma) {
        for (TurmaEmSala tes : ensalamento) {
            if (tes.turma == turma) {
                return tes.sala;
            }
        }
        return null;
    }

    public boolean salaDisponivel(Sala sala, int horario) {
        for (TurmaEmSala tes : ensalamento) {
            if (tes.sala == sala) {
                if (tes.turma.horarios.contains(horario)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean salaDisponivel(Sala sala, ArrayList<Integer> horarios) {
        for (int horario : horarios) {
            if (!salaDisponivel(sala, horario)) {
                return false;
            }
        }
        return true;
    }

    public boolean alocar(Turma turma, Sala sala) {
        if (turma.acessivel && !sala.acessivel) {
            return false;
        }

        if (turma.numAlunos > sala.capacidade) {
            return false;
        }

        if (!salaDisponivel(sala, turma.horarios)) {
            return false;
        }

        ensalamento.add(new TurmaEmSala(turma, sala));
        return true;
    }

    public void alocarTodas() {
        ArrayList<Turma> turmasOrdenadas = new ArrayList<>(turmas);
        turmasOrdenadas.sort((t1, t2) -> t2.numAlunos - t1.numAlunos);

        for (Turma turma : turmasOrdenadas) {
            Sala melhorSala = null;
            int menorSobra = Integer.MAX_VALUE;

            for (Sala sala : salas) {
                if (getSala(turma) != null) {
                    break;
                }

                if (turma.acessivel && !sala.acessivel) {
                    continue;
                }

                if (turma.numAlunos > sala.capacidade) {
                    continue;
                }

                if (!salaDisponivel(sala, turma.horarios)) {
                    continue;
                }

                int sobra = sala.capacidade - turma.numAlunos;

                if (sobra < menorSobra) {
                    menorSobra = sobra;
                    melhorSala = sala;
                }
            }

            if (melhorSala != null) {
                alocar(turma, melhorSala);
            }
        }
    }

    public int getTotalTurmasAlocadas() {
        int total = 0;
        for (TurmaEmSala tes : ensalamento) {
            if (tes.sala != null) {
                total++;
            }
        }
        return total;
    }

    public int getTotalEspacoLivre() {
        int total = 0;
        for (TurmaEmSala tes : ensalamento) {
            total += tes.sala.capacidade - tes.turma.numAlunos;
        }
        return total;
    }

    public String relatorioResumoEnsalamento() {
        StringBuilder sb = new StringBuilder();
        sb.append("Total de Salas: ").append(salas.size()).append("\n");
        sb.append("Total de Turmas: ").append(turmas.size()).append("\n");
        sb.append("Turmas Alocadas: ").append(getTotalTurmasAlocadas()).append("\n");
        sb.append("Espaços Livres: ").append(getTotalEspacoLivre());
        return sb.toString();
    }

    public String relatorioTurmasPorSala() {
        StringBuilder sb = new StringBuilder();
        sb.append(relatorioResumoEnsalamento()).append("\n");

        for (Sala sala : salas) {
            sb.append("\n--- ").append(sala.getDescricao()).append(" ---\n");

            for (TurmaEmSala tes : ensalamento) {
                if (tes.sala == sala) {
                    sb.append("\n").append(tes.turma.getDescricao()).append("\n");
                }
            }
        }

        return sb.toString();
    }

    public String relatorioSalasPorTurma() {
        StringBuilder sb = new StringBuilder();
        sb.append(relatorioResumoEnsalamento()).append("\n");

        for (Turma turma : turmas) {
            sb.append("\n").append(turma.getDescricao()).append("\n");

            Sala sala = getSala(turma);
            if (sala != null) {
                sb.append("Sala: ").append(sala.getDescricao()).append("\n");
            } else {
                sb.append("Sala: SEM SALA\n");
            }
        }

        return sb.toString();
    }
}