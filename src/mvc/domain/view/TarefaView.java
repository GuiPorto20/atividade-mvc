package mvc.domain.view;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import mvc.domain.controller.TarefaController;
import mvc.domain.model.dto.tarefa.Tarefa;

public class TarefaView {


    private Scanner scanner;

    private TarefaController controller;

    public TarefaView() {

         scanner = new Scanner(System.in);

        controller = new TarefaController();
    }

    public void iniciar() {

        int opcao;

        do {

            System.out.println("\n=== MENU ===");

            System.out.println("1 - Cadastrar");

            System.out.println("2 - Listar");

            System.out.println("3 - Concluir");

            System.out.println("4 - Remover");

            System.out.println("0 - Sair");

            opcao = scanner.nextInt();

            scanner.nextLine();

            switch (opcao) {

                case 1 -> cadastrar();

                case 2 -> listar();

                case 3 -> concluir();

                case 4 -> remover();

            }

        } while (opcao != 0);
    }

    private void cadastrar() {

        System.out.print("Título: ");

        String titulo = scanner.nextLine();

        System.out.print("Descrição: ");

        String descricao = scanner.nextLine();

        System.out.print("Data (AAAA-MM-DD): ");

        LocalDate data =
                LocalDate.parse(scanner.nextLine());

        boolean sucesso =
                controller.cadastrarTarefa(
                        titulo,
                        descricao,
                        data
                );

        if (sucesso) {

            System.out.println("Tarefa cadastrada.");

        } else {

            System.out.println("Erro.");
        }
    }

    private void listar() {

        List<Tarefa> tarefas =
                controller.listarTarefas();

        for (int i = 0; i < tarefas.size(); i++) {

            System.out.println("\n[" + i + "]");

            System.out.println(tarefas.get(i));
        }
    }

    private void concluir() {

        listar();

        System.out.print("Índice: ");

        int indice = scanner.nextInt();

        controller.concluirTarefa(indice);
    }

    private void remover() {

        listar();

        System.out.print("Índice: ");

        int indice = scanner.nextInt();

        controller.removerTarefa(indice);
    }
	
	
}
