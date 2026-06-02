public class Disciplina {

    private String codigo;
    private String nome;

    public Disciplina(String cod, String nome) {
        this.codigo = cod;
        this.nome = nome;
    }

    public void setCodigo(String cod) {
        this.codigo = cod;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getNome() {
        return this.nome;
    }

    // Método imprimeInfo() para ser usado em SistemaAcademico.java
    public void imprimeInfo() {
        System.out.println(this.getNome() + " (Código: " + this.getCodigo() + ")");
    }

    @Override
    public String toString() {
        return nome + " (Código: " + codigo + ")";
    }
}