package org.example.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.example.model.Task;
import org.example.service.TaskService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TaskAppGUI extends Application {

    private final TaskService service = new TaskService();
    private final ListView<Task> taskListView = new ListView<>();
    private final TextField txtDesc = new TextField();
    private final DatePicker datePicker = new DatePicker();
    private final ComboBox<String> cmbPriority = new ComboBox<>();
    private boolean darkMode = false;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        // Ícone do app
        Image icon = new Image(getClass().getResourceAsStream("/icon.png"));
        primaryStage.getIcons().add(icon);

        // Título
        Label lblTitle = new Label("Minhas Tarefas");
        lblTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        // Lista de tarefas
        taskListView.setPrefHeight(300);
        atualizarLista();
        taskListView.setCellFactory(lv -> new ListCell<Task>() {
            @Override
            protected void updateItem(Task item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item.toString());
                    if (item.isCompleted()) {
                        setStyle("-fx-text-fill: gray; -fx-strikethrough: true;");
                    } else if ("Alta".equals(item.getPriority())) {
                        setStyle("-fx-text-fill: red;");
                    } else if ("Média".equals(item.getPriority())) {
                        setStyle("-fx-text-fill: orange;");
                    } else {
                        setStyle("-fx-text-fill: green;");
                    }
                }
            }
        });

        // Configura DatePicker para dd/MM/yyyy
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        datePicker.setPromptText("dd/MM/yyyy");
        datePicker.setConverter(new StringConverter<LocalDate>() {
            @Override
            public String toString(LocalDate date) {
                if (date != null) {
                    return formatter.format(date);
                } else {
                    return "";
                }
            }

            @Override
            public LocalDate fromString(String string) {
                if (string != null && !string.isEmpty()) {
                    return LocalDate.parse(string, formatter);
                } else {
                    return null;
                }
            }
        });

        // Campos de entrada
        txtDesc.setPromptText("Descrição");
        cmbPriority.getItems().addAll("Baixa", "Média", "Alta");
        cmbPriority.setValue("Baixa");

        HBox inputBox = new HBox(10, txtDesc, datePicker, cmbPriority);
        inputBox.setPadding(new Insets(10));

        // Botões
        Button btnAdd = new Button("Adicionar");
        btnAdd.setId("btnAdd");
        Button btnRemove = new Button("Remover");
        btnRemove.setId("btnRemove");
        Button btnComplete = new Button("Concluir");
        btnComplete.setId("btnComplete");
        Button btnToggleMode = new Button("🌙 Dark/Light");
        btnToggleMode.setId("btnToggleMode");

        HBox buttonBox = new HBox(10, btnAdd, btnRemove, btnComplete, btnToggleMode);
        buttonBox.setPadding(new Insets(10));

        // Layout principal
        VBox root = new VBox(10, lblTitle, taskListView, inputBox, buttonBox);
        root.setPadding(new Insets(15));

        // Cena
        Scene scene = new Scene(root, 700, 480);

        // CSS Light padrão
        scene.getStylesheets().add(getClass().getResource("/css/light.css").toExternalForm());

        // Ações dos botões
        btnAdd.setOnAction(e -> adicionarTarefa());
        btnRemove.setOnAction(e -> removerTarefa());
        btnComplete.setOnAction(e -> marcarConcluida());
        btnToggleMode.setOnAction(e -> {
            darkMode = !darkMode;
            scene.getStylesheets().clear();
            if (darkMode) {
                scene.getStylesheets().add(getClass().getResource("/css/dark.css").toExternalForm());
            } else {
                scene.getStylesheets().add(getClass().getResource("/css/light.css").toExternalForm());
            }
        });

        primaryStage.setScene(scene);
        primaryStage.setTitle("Minhas Tarefas");
        primaryStage.show();
    }

    private void atualizarLista() {
        List<Task> tarefas = service.listTasks();
        taskListView.getItems().setAll(tarefas);
    }

    private void adicionarTarefa() {
        String descricao = txtDesc.getText().trim();
        LocalDate data = datePicker.getValue(); // pega a data do DatePicker
        String prioridade = cmbPriority.getValue();

        if (!descricao.isEmpty()) {
            service.addTask(descricao, data, prioridade);
            txtDesc.clear();
            datePicker.setValue(null);  // limpa a seleção
            cmbPriority.setValue("Baixa");
            atualizarLista();
        }
    }

    private void removerTarefa() {
        Task selected = taskListView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            int index = taskListView.getItems().indexOf(selected);
            service.removeTask(index);
            atualizarLista();
        }
    }

    private void marcarConcluida() {
        Task selected = taskListView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            int index = taskListView.getItems().indexOf(selected);
            service.markTaskCompleted(index);
            atualizarLista();
        }
    }
}
