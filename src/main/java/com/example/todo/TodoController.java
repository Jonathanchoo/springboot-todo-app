
package com.example.todo;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoRepository repo;

    public TodoController(TodoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Todo> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Todo create(@Valid @RequestBody Todo todo) {
        return repo.save(todo);
    }

    @PutMapping("/{id}")
    public Todo update(@PathVariable Long id, @Valid @RequestBody Todo todo) {
        Todo existing = repo.findById(id)
                .orElseThrow(() -> new TodoNotFoundException("Todo not found with id " + id));

        existing.setTitle(todo.getTitle());
        existing.setCompleted(todo.isCompleted());
        return repo.save(existing);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            throw new TodoNotFoundException("Todo not found with id " + id);
        }
        repo.deleteById(id);
    }
}
