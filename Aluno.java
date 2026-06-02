public class Aluno extends Pessoa {

    private String matricula = "";
    private String dataNascimento;

    public Aluno() {
        System.out.println("Instanciando um objeto da classe Aluno.\n");
    }

    public Aluno(String cpf, String nome, String dataNascimento, String endereco) {
        super(cpf, nome, endereco);
        this.dataNascimento = dataNascimento;
        this.matricula = "MAT-" + cpf.substring(0, 3).replace(".", "") + "-" + (System.currentTimeMillis() % 10000);
    }

    public void setMatricula(String mat) {
        this.matricula = mat;
    }

    public String getMatricula() {
        return this.matricula;
    }

    // Sobrescreve o método imprimeInfo da classe Pessoa
    @Override
    public void imprimeInfo() {
        // Chama o imprimeInfo da classe pai para imprimir Nome e CPF
        super.imprimeInfo();
        System.out.println("  Matrícula: " + this.matricula + ", Data Nasc: " + this.dataNascimento);
    }

    @Override
    public String toString() {
        return "Aluno [Matrícula=" + matricula + ", Nome=" + getNome() + ", CPF=" + getCpf() + "]";
    }
}