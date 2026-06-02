import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaAcademico {

    public static void main(String args[]) {

        final int QTDALUNOS = 5;
        final int QTDDISCIPLINAS = 5;
        final int QTDTURMAS = 5;
        Scanner entrada = new Scanner(System.in);

        Aluno listaAlunosUFOP[] = new Aluno[QTDALUNOS];

        // instanciando alunos utilizando construtor com parâmetros
        listaAlunosUFOP[0] = new Aluno("000.000.000-00", "ZeroZero", "00.0.0000", "Rua Zero numero 0");
        listaAlunosUFOP[1] = new Aluno("111.111.111-11", "UmUm", "11.1.1111", "Rua Um numero 1");
        listaAlunosUFOP[2] = new Aluno("222.222.222-22", "DoisDois", "22.2.2222", "Rua Dois numero 2");
        listaAlunosUFOP[3] = new Aluno("333.333.333-33", "TresTres", "33.3.3333", "Rua Tres numero 3");
        listaAlunosUFOP[4] = new Aluno("444.444.444-44", "QuatroQuatro", "44.4.4444", "Rua Quatro numero 4");

        SistemaAcademico.imprimeAlunos(listaAlunosUFOP);

        Disciplina gradeCurricular[] = new Disciplina[QTDDISCIPLINAS];

        // instanciando disciplinas utilizando construtor com parâmetros
        gradeCurricular[0] = new Disciplina("CSI101", "Programação de Computadores I");
        gradeCurricular[1] = new Disciplina("CSI102", "Programação de Computadores II");
        gradeCurricular[2] = new Disciplina("CSI103", "AEDS I");
        gradeCurricular[3] = new Disciplina("CSI104", "AEDS II");
        gradeCurricular[4] = new Disciplina("CSI11x5", "AEDS III");

        imprimeDisciplinas(gradeCurricular);

        Turma listaTurmas[] = new Turma[QTDTURMAS];

        // instanciando uma turma de CSI101 (passando qtdAulas no construtor da Turma se implementou)
        listaTurmas[0] = new Turma(gradeCurricular[0], 2025, 1, 11, 10);
        // instanciando uma turma de CSI102
        listaTurmas[1] = new Turma(gradeCurricular[1], 2025, 1, 11, 10);

        // matriculando alunos na turma de CSI101
        listaTurmas[0].matricularAluno(listaAlunosUFOP[0]);
        listaTurmas[0].matricularAluno(listaAlunosUFOP[1]);
        listaTurmas[0].matricularAluno(listaAlunosUFOP[2]);
        // matriculando alunos na turma de CSI102
        listaTurmas[1].matricularAluno(listaAlunosUFOP[3]);
        listaTurmas[1].matricularAluno(listaAlunosUFOP[4]);

        imprimeTurmas(listaTurmas);

        System.out.println("\nLançamento das notas para as turmas cadastradas:\n");

        // Loop para lançamento de notas com tratamento de exceções
        for (int i = 0; i < listaTurmas.length; i++) {
            if (listaTurmas[i] != null) {
                System.out.println("\n--- Lançamento de notas para Turma: " +
                        listaTurmas[i].getNomeDisciplina() + "(" +
                        listaTurmas[i].getCodDisciplina() + " - " +
                        listaTurmas[i].getTurma() + ") ---");

                for (int j = 0; j < listaTurmas[i].getQtdMatriculados(); j++) {
                    MatriculaTurma matriculaAtual = listaTurmas[i].getMatricula(j); // Pega a matrícula de forma segura
                    if (matriculaAtual != null && matriculaAtual.getAluno() != null) {
                        try {
                            float tmpNota, tmpNotaEE;
                            int tmpFaltas;

                            System.out.println("\nAluno: " + matriculaAtual.getAluno().getNome() +
                                    " (Matrícula: " + matriculaAtual.getMatricula() + ")");
                            System.out.println("Informe a nota final, nota do exame especial e a quantidade de faltas:");

                            System.out.print("Nota final: ");
                            tmpNota = entrada.nextFloat();

                            System.out.print("Nota exame especial (-1 se não houver): ");
                            tmpNotaEE = entrada.nextFloat();

                            System.out.print("Faltas: ");
                            tmpFaltas = entrada.nextInt();
                            entrada.nextLine(); // Consome a quebra de linha pendente após nextInt()

                            listaTurmas[i].lancarNota(matriculaAtual.getAluno(), tmpNota, tmpNotaEE, tmpFaltas);

                        } catch (InputMismatchException e) {
                            System.out.println("⚠️ Entrada inválida. Notas e faltas devem ser números. Tente novamente.");
                            entrada.nextLine(); // Limpa o buffer de entrada para evitar loop infinito
                        } catch (NullPointerException e) {
                            System.out.println("⚠️ Erro: Dados do aluno ou matrícula são nulos. " + e.getMessage());
                        } catch (Exception e) { // Captura qualquer outra exceção inesperada
                            System.out.println("⚠️ Erro inesperado durante o lançamento de notas: " + e.getMessage());
                        }
                    } else {
                        System.out.println("⚠️ Não foi possível acessar os dados da matrícula do aluno " + (j + 1) + ".");
                    }
                }
            }
        }

        System.out.println("\nDiário de classe após lançamento de notas:");
        for (int i = 0; i < listaTurmas.length; i++) {
            if (listaTurmas[i] != null) {
                listaTurmas[i].imprimirDiarioClasse();
            }
        }

        entrada.close();
    }

    public static void imprimeAlunos(Aluno lista[]) {
        System.out.println("\nRelação de alunos cadastrados no sistema acadêmico da UFOP:\n");
        if (lista == null || lista.length == 0) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] != null) {
                System.out.print((i + 1) + ". ");
                lista[i].imprimeInfo();
            } else {
                System.out.println((i + 1) + ". Posição de aluno vazia.");
            }
        }
    }

    public static void imprimeDisciplinas(Disciplina lista[]) {
        System.out.println("\nRelação de disciplinas cadastradas no sistema acadêmico da UFOP:\n");
        if (lista == null || lista.length == 0) {
            System.out.println("Nenhuma disciplina cadastrada.");
            return;
        }
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] != null) {
                System.out.print((i + 1) + ". ");
                lista[i].imprimeInfo();
            } else {
                System.out.println((i + 1) + ". Posição de disciplina vazia.");
            }
        }
    }

    public static void imprimeTurmas(Turma lista[]) {
        System.out.println("\nRelação de turmas cadastradas no sistema acadêmico da UFOP:\n");
        if (lista == null || lista.length == 0) {
            System.out.println("Nenhuma turma cadastrada.");
            return;
        }
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] != null) {
                System.out.print((i + 1) + ". ");
                lista[i].imprimeInfo();
            } else {
                System.out.println((i + 1) + ". Posição de turma vazia.");
            }
        }
    }
}