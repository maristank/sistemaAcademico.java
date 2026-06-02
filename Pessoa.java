public abstract class Pessoa {

    private String cpf;
    private String nome;
    private String endereco;

    private static int idCounter = 0;

    public Pessoa() {
        System.out.println("Instanciando um objeto da classe Pessoa.");
        idCounter++;
    }

    public Pessoa(String cpf, String nome, String end) {
        this.cpf = cpf;
        this.nome = nome;
        this.endereco = end;
        idCounter++;
    }

    public void setCpf(String str) {
        this.cpf = str;
    }

    public void setNome(String str) {
        this.nome = str;
    }

    public void setEndereco(String end) {
        this.endereco = end;
    }

    public String getCpf() {
        return this.cpf;
    }

    public String getNome() {
        return this.nome;
    }

    // Retorna o contador global de IDs, não o ID de uma pessoa específica
    public static int getTotalPessoasCriadas() { // Alterado para refletir o uso estático
        return idCounter;
    }

    public String getEndereco() {
        return this.endereco;
    }

    public void imprimeInfo() {
        System.out.println("Nome: " + this.getNome() + ", CPF: " + this.getCpf());
    }
}