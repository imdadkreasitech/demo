package com.testing.demo.todo;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TodoRepository {

    private final List<Todo> todos = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    public List<Todo> findAll() {
        return todos;
    }

    public Todo save(Todo todo) {
        if (todo.getId() == null) {
            todo.setId(counter.incrementAndGet());
            todos.add(todo);
        } else {
            Optional<Todo> existingTodo = findById(todo.getId());
            if (existingTodo.isPresent()) {
                int index = todos.indexOf(existingTodo.get());
                todos.set(index, todo);
            } else {
                todo.setId(counter.incrementAndGet());
                todos.add(todo);
            }
        }
        return todo;
    }

    public Optional<Todo> findById(Long id) {
        return todos.stream().filter(todo -> todo.getId().equals(id)).findFirst();
    }

    public void deleteById(Long id) {
        todos.removeIf(todo -> todo.getId().equals(id));
    }
}