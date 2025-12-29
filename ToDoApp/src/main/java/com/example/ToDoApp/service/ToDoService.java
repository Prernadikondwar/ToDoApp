package com.example.ToDoApp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ToDoApp.model.ToDo;
import com.example.ToDoApp.repo.ToDoRepository;

@Service
public class ToDoService {
    
    @Autowired
    private ToDoRepository repository;
    
    public List<ToDo> getAllToDoItems() {
        return repository.findAll();
    }
    
    public Optional<ToDo> getToDoItemById(Long id) {
        return repository.findById(id);
    }
    
    public ToDo saveOrUpdateToDoItem(ToDo todo) {
        return repository.save(todo);
    }
    
    public boolean updateStatus(Long id) {
        Optional<ToDo> optionalTodo = repository.findById(id);
        if (optionalTodo.isPresent()) {
            ToDo todo = optionalTodo.get();
            todo.setStatus(!todo.getStatus());
            repository.save(todo);
            return true;
        }
        return false;
    }
    
    public boolean deleteToDoItem(Long id) {
        Optional<ToDo> optionalTodo = repository.findById(id);
        if (optionalTodo.isPresent()) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
