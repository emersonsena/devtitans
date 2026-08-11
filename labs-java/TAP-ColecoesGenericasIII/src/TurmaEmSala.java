public class TurmaEmSala {
    Turma turma;
    Sala sala;

    TurmaEmSala(Turma turma, Sala sala) {
        this.turma = turma;
        this.sala = sala;
    }

    TurmaEmSala() {
        this.turma = new Turma();
        this.sala = new Sala();
    }
}
