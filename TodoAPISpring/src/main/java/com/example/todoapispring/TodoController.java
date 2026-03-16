
package com.example.todoapispring;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/todos")
public class TodoController {

    private static List<Todo> todoList;

    public TodoController() {
        todoList = new ArrayList<>();
        todoList.add(new Todo(1, false, "delectus aut autem", 1));
        todoList.add(new Todo(2, false, "quis ut nam facilis et officia qui", 1));
    }

    @GetMapping()
    public ResponseEntity<List<Todo>> getTodos() {
        return ResponseEntity.status(HttpStatus.OK).body(todoList);
    }


    @PostMapping()
    public ResponseEntity<Todo> createTodo(@RequestBody Todo newTodo) {
        todoList.add(newTodo);
        return ResponseEntity.status(HttpStatus.CREATED).body(newTodo);
    }

    @GetMapping("/{todoId}")
    public ResponseEntity<?> getTodoById(@PathVariable Long todoId) {
        for (Todo todo : todoList) {
            if (todo.getId().equals(todoId.intValue())) {
                return ResponseEntity.ok(todo);
            }
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("Todo not found"));
    }

    @DeleteMapping("/{todoId}")
    public ResponseEntity<?> deleteTodo(@PathVariable Long todoId) {
        for (int i = 0; i < todoList.size(); i++) {
            if (todoList.get(i).getId().equals(todoId.intValue())) {
                todoList.remove(i);
                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("Todo not found. Cannot delete."));
    }

    @PatchMapping("/{todoId}")
    public ResponseEntity<?> updateTodo(
            @PathVariable Long todoId,
            @RequestBody Todo updatedFields) {
        System.out.println("received todo :" + updatedFields);

        for (Todo existingTodo : todoList) {
            if (existingTodo.getId().equals(todoId.intValue())) {
                if (updatedFields.getTitle() != null) {
                    existingTodo.setTitle(updatedFields.getTitle());
                }
                if (updatedFields.isCompleted() != null) {
                    existingTodo.setCompleted(updatedFields.isCompleted());
                }
                if (updatedFields.getUserId() != null) {
                    existingTodo.setUserId(updatedFields.getUserId());
                }
                return ResponseEntity.ok(existingTodo);
            }
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("Todo not found. Cannot update."));
    }
}