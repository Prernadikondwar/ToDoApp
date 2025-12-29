package com.example.ToDoApp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "todos")
public class ToDo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "task_name", nullable = false)
    private String taskName;

    @Column(name = "description")
    private String description;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    private Boolean status = false;

    // Constructors
    public ToDo() {
        this.createdDate = LocalDateTime.now();
    }

    public ToDo(String taskName, String description) {
        this.taskName = taskName;
        this.description = description;
        this.createdDate = LocalDateTime.now();
    }

    // Getters & Setters
    public Long getId() { 
        return id; 
    }
    public void setId(Long id) { 
        this.id = id; 
    }

    public String getTaskName() { 
        return taskName; 
    }
    public void setTaskName(String taskName) { 
        this.taskName = taskName; 
    }

    public String getDescription() { 
        return description; 
    }
    public void setDescription(String description) { 
        this.description = description; 
    }

    public LocalDateTime getCreatedDate() { 
        return createdDate; 
    }
    public void setCreatedDate(LocalDateTime createdDate) { 
        this.createdDate = createdDate; 
    }

    public Boolean getStatus() { 
        return status; 
    }
    public void setStatus(Boolean status) { 
        this.status = status; 
    }
}
