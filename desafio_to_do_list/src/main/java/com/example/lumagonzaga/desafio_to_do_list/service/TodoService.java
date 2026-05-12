package com.example.lumagonzaga.desafio_to_do_list.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.lumagonzaga.desafio_to_do_list.entity.Todo;

@Service// A anotação @Service indica que esta classe é um componente de serviço no Spring, responsável por conter a lógica de negócios da aplicação.
public class TodoService {

    public TodoService(TodoRepository todoRepository) {
        this.todoLista = todoRepository; // O this.todoLista é uma variável de instância que armazena a lista de objetos do tipo Todo. O todoRepository é uma interface que estende JpaRepository, e é responsável por realizar operações de persistência no banco de dados. A atribuição this.todoLista = todoRepository indica que a lista de objetos do tipo Todo será preenchida com os dados recuperados do banco de dados por meio do todoRepository.
    }

    public List<Todo> create() {// Lógica para criar uma nova lista de Todo. O Todo é uma classe que foi criada na pasta entity.
        todoRepository.save(todo);//O todoRepository é uma interface que estende JpaRepository, e é responsável por realizar operações de persistência no banco de dados. O método save() é utilizado para salvar um objeto do tipo Todo no banco de dados.
    }

    public List<Todo> list() {
    
        Sort sort = Sort.by("prioridade").descending().and(//O método Sort.by() é utilizado para criar um objeto Sort que define a ordenação dos resultados. Neste caso, os resultados serão ordenados primeiro pela propriedade "prioridade" em ordem decrescente (descending()) e, em seguida, pela propriedade "nome" em ordem crescente (ascending()). A ordenação é aplicada ao recuperar os objetos do tipo Todo do banco de dados.
            Sort.by("nome").ascending());
        return todoRepository.findAll(sort);//O método findAll() é utilizado para recuperar todos os objetos do tipo Todo do banco de dados, aplicando a ordenação definida pelo objeto Sort.

        public List<Todo> update(Todo todo) {
            return list();
    }

        public List<Todo> delete() {
        // Lógica para criar uma nova lista
    }
}