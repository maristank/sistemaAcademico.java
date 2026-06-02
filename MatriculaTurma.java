public class MatriculaTurma {
    private Aluno aluno;
    private Turma turma; // Adicionado para acessar informações da turma, como qtdAulas
    private float notaFinal = 0;
    private float notaExameEspecial = -1;
    private int qtdFaltas = 0;

    public MatriculaTurma(Aluno a, Turma t) {
        this.aluno = a;
        this.turma = t; // Armazena a referência à turma
    }

    public String getMatricula() {
        try {
            if (this.aluno == null) {
                throw new NullPointerException("Aluno não associado a esta matrícula.");
            }
            return this.aluno.getMatricula();
        } catch (NullPointerException e) {
            System.out.println("⚠️ Erro: " + e.getMessage());
            return "MATRÍCULA INDISPONÍVEL";
        }
    }

    public Aluno getAluno() {
        return this.aluno;
    }

    public String infoSituacao() {
        String situacao = "";
        // Assumindo que a turma tem um método getQtdAulas()
        int limiteFaltas = (turma != null) ? (int) (turma.getQtdAulas() * 0.25) : 0; // 25% de faltas permitidas

        if (this.qtdFaltas > limiteFaltas) {
            situacao = "REPROVADO POR FALTA";
        } else if (this.notaFinal >= 60) {
            situacao = "APROVADO";
        } else if (this.notaFinal >= 40 && this.notaExameEspecial >= 60) {
            situacao = "APROVADO APÓS EE";
        } else {
            situacao = "REPROVADO POR NOTA";
        }

        return String.format("NF: %.1f | NEE: %.1f | Faltas: %d | Situação: %s",
                this.notaFinal, this.notaExameEspecial, this.qtdFaltas, situacao);
    }

    public void lancamentoNotas(float nf, float nee, int f) {
        // Tratamento de exceção para valores inválidos de notas/faltas
        try {
            if (nf < 0 || nf > 100 || nee < -1 || nee > 100 || f < 0) {
                throw new IllegalArgumentException("Valores de notas ou faltas inválidos.");
            }
            this.notaFinal = nf;
            this.notaExameEspecial = nee;
            this.qtdFaltas = f;
            System.out.println("Notas lançadas para " + aluno.getNome());
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Erro no lançamento de notas: " + e.getMessage());
        }
    }

    // Métodos getters para as notas e faltas
    public float getNotaFinal() {
        return notaFinal;
    }

    public float getNotaExameEspecial() {
        return notaExameEspecial;
    }

    public int getQtdFaltas() {
        return qtdFaltas;
    }

    @Override
    public String toString() {
        return "Matrícula: " + getMatricula() + " - " + aluno.getNome() +
                " | NF: " + notaFinal + ", NEE: " + notaExameEspecial +
                ", Faltas: " + qtdFaltas;
    }
}