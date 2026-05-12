package com.example.lumagonzaga.desafio_to_do_list.controller;

import com.example.lumagonzaga.desafio_to_do_list.model.Todo;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.lumagonzaga.desafio_to_do_list.service.TodoService;
import org.springframework.web.bind.annotation.*;

    
    @RestController
    @RequestMapping("/api/todos")
public class TodoController {

    private TodoService todoService = todoService;// Instancia do serviço de tarefas

    @PostMapping // Endpoint para criar uma nova tarefa
    List<Todo> create(@RequestBody Todo todo) {// Recebe a tarefa no corpo da requisição e chama o serviço para criar a tarefa
        return todoService.create(todo);
    }

    @GetMapping // Endpoint para listar todas as tarefas
    List<Todo> list() {
        return todoService.list();
    }

    @PutMapping // Endpoint para atualizar uma tarefa existente
    List<Todo> update(@RequestBody Todo todo) {// Recebe a tarefa atualizada no corpo da requisição e chama o serviço para atualizar a tarefa
        return todoService.update(todo);
    }

    @DeleteMapping("{id}") // Endpoint para deletar uma tarefa por ID
    List<Todo> delete(@PathVariable("id") Long id) {// Recebe o ID da tarefa a ser deletada na URL e chama o serviço para deletar a tarefa
        return todoService.delete(id);
    }
}