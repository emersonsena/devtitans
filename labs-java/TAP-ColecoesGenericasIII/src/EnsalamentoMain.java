public class EnsalamentoMain {
    public static void main(String[] args) {

        Ensalamento ensalamento = new Ensalamento();

        // Salas
        Sala sala101 = new Sala(6, 101, 50, true);
        Sala sala102 = new Sala(6, 102, 100, true);
        Sala sala203 = new Sala(6, 203, 50, false);
        Sala sala204 = new Sala(6, 204, 100, false);

        ensalamento.addSala(sala101);
        ensalamento.addSala(sala102);
        ensalamento.addSala(sala203);
        ensalamento.addSala(sala204);

        // Turmas
        Turma algoritmos = new Turma("Algoritmos e Estrutura de Dados I", "Edleno Silva", 60, false);
        algoritmos.addHorario(1); // segunda 8hs
        algoritmos.addHorario(15); // quarta 8hs
        algoritmos.addHorario(29); // sexta 8hs

        Turma tecnicas = new Turma("Técnicas de Programação", "Horácio Fernandes", 50, false);
        tecnicas.addHorario(11); // terça 14hs
        tecnicas.addHorario(25); // quinta 14hs
        tecnicas.addHorario(32); // sexta 14hs

        Turma labC = new Turma("Laboratório de Programação C", "Edson Nascimento", 25, true);
        labC.addHorario(1); // segunda 8hs
        labC.addHorario(15); // quarta 8hs
        labC.addHorario(29); // sexta 8hs

        Turma redes = new Turma("Redes de Computadores", "Edjair Souza", 70, true);
        redes.addHorario(2); // segunda 10hs
        redes.addHorario(16); // quarta 10hs

        ensalamento.addTurma(algoritmos);
        ensalamento.addTurma(tecnicas);
        ensalamento.addTurma(labC);
        ensalamento.addTurma(redes);

        // Aloca automaticamente
        ensalamento.alocarTodas();

        // Relatórios
        System.out.println(ensalamento.relatorioResumoEnsalamento());
        System.out.println();
        System.out.println("=========================");
        System.out.println();
        System.out.println(ensalamento.relatorioTurmasPorSala());
        System.out.println();
        System.out.println("=========================");
        System.out.println();
        System.out.println(ensalamento.relatorioSalasPorTurma());
    }
}
