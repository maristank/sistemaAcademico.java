public class Turma {

    private Disciplina disciplina;
    private int ano;
    private int semestre;
    private int turma;
    private int qtdVagas;
    private int qtdAlunosMatriculados = 0;
    private MatriculaTurma[] listaMatriculas;
    private int qtdAulas; // Adicionado para a lógica de faltas (exemplo)

    public Turma(Disciplina disc, int ano, int semestre, int numeroTurma, int qtdVagas) {
        this.disciplina = disc;
        this.ano = ano;
        this.semestre = semestre;
        this.turma = numeroTurma;
        this.qtdVagas = qtdVagas;
        this.listaMatriculas = new MatriculaTurma[qtdVagas];
        this.qtdAulas = 60;
    }

    public void matricularAluno(Aluno aluno) {
        try {
            if (qtdAlunosMatriculados >= qtdVagas) {
                throw new IllegalStateException("Não há vagas disponíveis na turma!");
            }
            // Passa a instância da Turma para o construtor de MatriculaTurma
            this.listaMatriculas[qtdAlunosMatriculados] = new MatriculaTurma(aluno, this);
            this.qtdAlunosMatriculados++;
            System.out.println("Aluno " + aluno.getNome() + " matriculado na turma " + this.getNomeDisciplina());
        } catch (IllegalStateException e) {
            System.out.println("⚠️ Erro ao matricular aluno: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Erro inesperado ao matricular aluno: " + e.getMessage());
        }
    }

    public String getCodDisciplina() {
        return this.disciplina.getCodigo();
    }

    public String getNomeDisciplina() {
        return this.disciplina.getNome();
    }

    public int getTurma() {
        return this.turma;
    }

    public int getQtdMatriculados() {
        return this.qtdAlunosMatriculados;
    }

    public MatriculaTurma getMatricula(int i) {
        // Tratamento de exceção para evitar ArrayIndexOutOfBoundsException
        try {
            if (i < 0 || i >= qtdAlunosMatriculados) {
                throw new IndexOutOfBoundsException("Índice de matrícula inválido: " + i);
            }
            return this.listaMatriculas[i];
        } catch (IndexOutOfBoundsException e) {
            System.out.println("⚠️ Erro: " + e.getMessage());
            return null;
        }
    }

    public void lancarNota(Aluno a, float nota, float notaEE, int faltas) {
        boolean alunoEncontrado = false;
        for (int i = 0; i < qtdAlunosMatriculados; i++) {
            // Verifica se a matrícula na lista não é nula antes de tentar acessar o aluno
            if (listaMatriculas[i] != null && a.equals(listaMatriculas[i].getAluno())) { // Use .equals() para comparar objetos Aluno
                try {
                    listaMatriculas[i].lancamentoNotas(nota, notaEE, faltas);
                    alunoEncontrado = true;
                    break;
                } catch (Exception e) {
                    System.out.println("⚠️ Erro ao lançar notas para o aluno " + a.getNome() + ": " + e.getMessage());
                }
            }
        }
        if (!alunoEncontrado) {
            System.out.println("⚠️ Aluno " + a.getNome() + " não encontrado nesta turma para lançamento de notas.");
        }
    }

    public void imprimirDiarioClasse() {
        System.out.println("\n--- DIÁRIO DE CLASSE ---");
        System.out.println("Turma: " + this.getNomeDisciplina() + " (" + this.getCodDisciplina() + " - " + this.getTurma() + ")");
        System.out.println("Ano: " + this.ano + ", Semestre: " + this.semestre);
        System.out.println("--------------------------------------------------");
        if (this.qtdAlunosMatriculados == 0) {
            System.out.println("Não há alunos matriculados nesta turma.");
        } else {
            System.out.println("Alunos matriculados (" + this.qtdAlunosMatriculados + "):");
            for (int i = 0; i < this.qtdAlunosMatriculados; i++) {
                if (this.listaMatriculas[i] != null) {
                    // Chamada correta para infoSituacao(), que retorna uma String
                    System.out.println("\t" + (i + 1) + ". " + this.listaMatriculas[i].getMatricula() + "\t" + this.listaMatriculas[i].infoSituacao());
                } else {
                    System.out.println("\t" + (i + 1) + ". Posição de matrícula vazia.");
                }
            }
        }
        System.out.println("--------------------------------------------------\n");
    }

    public void imprimeInfo() {
        System.out.println("Turma: " + this.getNomeDisciplina() + " (" + this.getCodDisciplina() + " - " + this.getTurma() + ")");
        if (this.qtdAlunosMatriculados > 0) {
            System.out.println("Alunos matriculados: " + this.qtdAlunosMatriculados);
            for (int i = 0; i < this.qtdAlunosMatriculados; i++) {
                if (this.listaMatriculas[i] != null) {
                    System.out.println("\t" + (i + 1) + ". " + this.listaMatriculas[i].getMatricula());
                }
            }
        } else {
            System.out.println("Não há alunos matriculados");
        }
    }

    public int getQtdAulas() {
        return qtdAulas;
    }
}