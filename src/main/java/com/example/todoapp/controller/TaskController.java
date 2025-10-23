package com.example.todoapp.controller;

import com.example.todoapp.model.Task;
import com.example.todoapp.repository.TaskDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TaskController {
    @Autowired
  TaskDao taskDao;
    @PostMapping("/task")
    public String taskAdded(@RequestBody Task task){
        int a= taskDao.addTask(task);
        return a>0?"Task added succesfully":"Task not added";
    }
    @GetMapping("/task")
    public  List<Task> getTaskList(){

        return taskDao.getTaskList();
    }
    @GetMapping("/task/{id}")
    public Task getTaskById(@PathVariable Long id){
        return taskDao.getTask(id);

    }
}
