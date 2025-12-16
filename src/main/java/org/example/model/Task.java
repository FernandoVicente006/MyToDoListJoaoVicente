package org.example.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Task implements Serializable {
    private static final long serialVersionUID = 1L;

    private String description;
    private boolean completed;
    private LocalDate dueDate;
    private String priority; // "Baixa", "Média", "Alta"

    public Task(String description, LocalDate dueDate, String priority) {
        this.description = description;
        this.dueDate = dueDate;
        this.priority = priority;
        this.completed = false;
    }

    public String getDescription() { return description; }
    public LocalDate getDueDate() { return dueDate; }
    public String getPriority() { return priority; }
    public boolean isCompleted() { return completed; }

    public void markCompleted() { this.completed = true; }

    @Override
    public String toString() {
        return String.format("%s [Data: %s | Prioridade: %s | %s]",
                description,
                dueDate != null ? dueDate : "sem data",
                priority,
                completed ? "✔ Concluída" : "✖ Pendente");
    }
}
