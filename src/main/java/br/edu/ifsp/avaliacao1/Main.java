package br.edu.ifsp.avaliacao1;

import br.edu.ifsp.avaliacao1.dao.AlunoDao;
import br.edu.ifsp.avaliacao1.modelo.Aluno;
import br.edu.ifsp.avaliacao1.util.JPAUtil;
import jakarta.persistence.EntityManager;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;


public class Main {

    private static final Scanner leitorTeclado = new Scanner(System.in);

    public static void main(String[] args) {

        EntityManager em = JPAUtil.getEntityManager();
        AlunoDao alunoDao = new AlunoDao(em);

        int opcao;

        do {
            exibirMenu();
            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> cadastrarAluno(alunoDao);
                case 2 -> excluirAluno(alunoDao);
                case 3 -> alterarAluno(alunoDao);
                case 4 -> buscarAluno(alunoDao);
                case 5 -> listarAlunos(alunoDao);
                case 6 -> System.out.println("\nEncerrando o programa...");
                default -> System.out.println("\nOpção inválida! Tente novamente.");
            }

        } while (opcao != 6);

        em.close();
        leitorTeclado.close();
    }


    private static void exibirMenu() {
        System.out.println("\n** CADASTRO DE ALUNOS **\n");
        System.out.println("1 - Cadastrar aluno");
        System.out.println("2 - Excluir aluno");
        System.out.println("3 - Alterar aluno");
        System.out.println("4 - Buscar aluno pelo nome");
        System.out.println("5 - Listar alunos (com status aprovação)");
        System.out.println("6 - FIM");
        System.out.print("\nDigite a opção desejada: ");
    }

    private static int lerOpcao() {
        while (!leitorTeclado.hasNextInt()) {
            System.out.print("Opção inválida! Digite um número: ");
            leitorTeclado.next();
        }
        int opcao = leitorTeclado.nextInt();
        leitorTeclado.nextLine(); // limpa o \n que ficou no buffer
        return opcao;
    }

    private static void cadastrarAluno(AlunoDao alunoDao) {
        System.out.println("\nCADASTRO DE ALUNO:");

        System.out.print("Digite o nome: ");
        String nome = leitorTeclado.nextLine();

        System.out.print("Digite o RA: ");
        String ra = leitorTeclado.nextLine();

        System.out.print("Digite o email: ");
        String email = leitorTeclado.nextLine();

        BigDecimal nota1 = lerNota(1);
        BigDecimal nota2 = lerNota(2);
        BigDecimal nota3 = lerNota(3);

        Aluno aluno = new Aluno(nome, ra, email, nota1, nota2, nota3);
        alunoDao.cadastrar(aluno);

        System.out.println("\nAluno cadastrado com sucesso!");
    }

    private static BigDecimal lerNota(int numero) {
        System.out.print("Digite a nota " + numero + ": ");
        while (!leitorTeclado.hasNextBigDecimal()) {
            System.out.print("Valor inválido! Digite novamente a nota " + numero + ": ");
            leitorTeclado.next();
        }
        BigDecimal nota = leitorTeclado.nextBigDecimal();
        leitorTeclado.nextLine();
        return nota;
    }

    private static void excluirAluno(AlunoDao alunoDao) {
        System.out.println("\nEXCLUIR ALUNO:");
        System.out.print("Digite o nome: ");
        String nome = leitorTeclado.nextLine();

        boolean removido = alunoDao.excluir(nome);

        if (removido) {
            System.out.println("\nAluno removido com sucesso!");
        } else {
            System.out.println("\nAluno não encontrado!");
        }
    }

    private static void alterarAluno(AlunoDao alunoDao) {
        System.out.println("\nALTERAR ALUNO:");
        System.out.print("Digite o nome: ");
        String nome = leitorTeclado.nextLine();

        Aluno aluno = alunoDao.buscarPorNome(nome);

        if (aluno == null) {
            System.out.println("\nAluno não encontrado!");
            return;
        }

        exibirDadosAluno(aluno);

        System.out.println("\nNOVOS DADOS:");

        System.out.print("Digite o nome: ");
        String novoNome = leitorTeclado.nextLine();

        System.out.print("Digite o RA: ");
        String novoRa = leitorTeclado.nextLine();

        System.out.print("Digite o email: ");
        String novoEmail = leitorTeclado.nextLine();

        BigDecimal novaNota1 = lerNota(1);
        BigDecimal novaNota2 = lerNota(2);
        BigDecimal novaNota3 = lerNota(3);

        alunoDao.alterar(nome, novoNome, novoRa, novoEmail, novaNota1, novaNota2, novaNota3);

        System.out.println("\nAluno Alterado com sucesso!");
    }

    private static void buscarAluno(AlunoDao alunoDao) {
        System.out.println("\nCONSULTAR ALUNO:");
        System.out.print("Digite o nome: ");
        String nome = leitorTeclado.nextLine();

        Aluno aluno = alunoDao.buscarPorNome(nome);

        if (aluno == null) {
            System.out.println("\nAluno não encontrado!");
        } else {
            exibirDadosAluno(aluno);
        }
    }

    private static void exibirDadosAluno(Aluno aluno) {
        System.out.println("Dados do aluno:");
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Email: " + aluno.getEmail());
        System.out.println("RA: " + aluno.getRa());
        System.out.println("Notas: " + aluno.getNota1() + " - " + aluno.getNota2() + " - " + aluno.getNota3());
    }

    private static void listarAlunos(AlunoDao alunoDao) {
        List<Aluno> alunos = alunoDao.buscarTodos();

        if (alunos.isEmpty()) {
            System.out.println("\nNenhum aluno cadastrado!");
            return;
        }

        System.out.println("\nExibindo todos os alunos:");

        for (Aluno aluno : alunos) {
            System.out.println();
            System.out.println("Nome: " + aluno.getNome());
            System.out.println("Email: " + aluno.getEmail());
            System.out.println("RA: " + aluno.getRa());
            System.out.println("Notas: " + aluno.getNota1() + " - " + aluno.getNota2() + " - " + aluno.getNota3());
            System.out.println("Media: " + aluno.getMedia());
            System.out.println("Situação: " + aluno.getSituacao());
        }
    }
}
