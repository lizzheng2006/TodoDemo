package com.demo.tododemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/todo")
public class TodoController {

    @Autowired
    private TodoRepository todoRepository;

    @PostMapping("/add")
    public String addTodo(@RequestParam String id,@RequestParam String name){
        Todo todo = new Todo();
        todo.setId(id);
        todo.setName(name);
        todo.setCompleted(false);
        todoRepository.save(todo);

        return "success";
    }

    @PostMapping("/update")
    public String updateTodo(@RequestParam String id,@RequestParam String name,@RequestParam boolean completed){
        Todo oldtodo =todoRepository.findById(id).get();
        oldtodo.setName(name);
        oldtodo.setCompleted(completed);
        todoRepository.save(oldtodo);

        return "success";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam String id){
        todoRepository.deleteById(id);

        return "success";
    }

    @GetMapping("/all")
    public Iterable<Todo> getAllTodo(){
        return todoRepository.findAll();
    }
}
