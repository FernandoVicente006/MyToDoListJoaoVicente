package org.example.ui;

import org.example.model.Task;
import org.example.service.TaskService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class TaskApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final TaskService service = new TaskService();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== SISTEMA DE GESTÃO DE TAREFAS =====");
            System.out.println("1. Adicionar tarefa");
            System.out.println("2. Listar tarefas");
            System.out.println("3. Marcar tarefa como concluída");
            System.out.println("4. Remover tarefa");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1 -> adicionarTarefa();
                case 2 -> listarTarefas();
                case 3 -> marcarConcluida();
                case 4 -> removerTarefa();
                case 5 -> {
                    System.out.println("Saindo... Tarefas salvas!");
                    return;
                }
                default -> System.out.println("Opção inválida. Tente novamente!");
            }
        }
    }

    private static void adicionarTarefa() {
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("Data limite (AAAA-MM-DD): ");
        String dataStr = scanner.nextLine();
        LocalDate data = null;
        try {
            if (!dataStr.isBlank()) data = LocalDate.parse(dataStr);
        } catch (Exception e) {
            System.out.println("⚠ Data inválida! A tarefa será criada sem data.");
        }

        System.out.print("Prioridade (Baixa, Média, Alta): ");
        String prioridade = scanner.nextLine();

        service.addTask(descricao, data, prioridade);
        System.out.println("✅ Tarefa adicionada com sucesso!");
    }

    private static void listarTarefas() {
        List<Task> tarefas = service.listTasks();
        if (tarefas.isEmpty()) {
            System.out.println("📭 Nenhuma tarefa encontrada.");
        } else {
            System.out.println("\n===== LISTA DE TAREFAS =====");
            for (int i = 0; i < tarefas.size(); i++) {
                System.out.println((i + 1) + ". " + tarefas.get(i));
            }
        }
    }

    private static void marcarConcluida() {
        listarTarefas();
        System.out.print("Número da tarefa para marcar concluída: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;
        service.markTaskCompleted(index);
        System.out.println("✅ Tarefa marcada como concluída!");
    }

    private static void removerTarefa() {
        listarTarefas();
        System.out.print("Número da tarefa para remover: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;
        service.removeTask(index);
        System.out.println("🗑️ Tarefa removida!");
    }
}
