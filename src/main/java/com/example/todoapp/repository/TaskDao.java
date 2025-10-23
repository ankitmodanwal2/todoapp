package com.example.todoapp.repository;

import com.example.todoapp.model.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskDao {
    @Autowired
    JdbcTemplate jdbcTemplate;
    public int addTask(Task task) {
    String sql= "INSERT INTO tasks (title, description, completed) VALUES (?, ?, ?)";
    return jdbcTemplate.update(sql,
            task.getTitle(),
            task.getDescription(),
            task.isCompleted());
    }

    public List<Task> getTaskList() {
       return jdbcTemplate.query("SELECT * FROM tasks;",  (rs, rowNum) -> {
           Task task = new Task();
           task.setId(rs.getLong("id"));
           task.setTitle(rs.getString("title"));
           task.setDescription( rs.getString("description"));
           task.setCompleted(rs.getBoolean("completed"));
           return task;
       });

    }

    public Task getTask(Long id) {
        String sql = "SELECT * FROM tasks where id=?";
       return  jdbcTemplate.queryForObject(sql, (rs, rowNum)->{
           Task task= new Task();
           task.setId(rs.getLong("id"));
           task.setTitle(rs.getString("title"));
           task.setDescription(rs.getString("description"));
           task.setCompleted(rs.getBoolean("completed"));
           return task;
       }, id );

    }
}
