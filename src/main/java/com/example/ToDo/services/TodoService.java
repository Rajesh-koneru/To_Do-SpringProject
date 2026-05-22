package com.example.ToDo.services;


import com.example.ToDo.DTO.TaskRequestDTO;
import com.example.ToDo.DTO.TaskResponseDTO;
import com.example.ToDo.Entities.Tasks;
import com.example.ToDo.Projections.TaskProjection;
import com.example.ToDo.Repository.todoRepository;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service

public class TodoService {

    private todoRepository todo;

    public TodoService(todoRepository todo) {
        this.todo=todo;
    }

    public TaskResponseDTO<List<TaskProjection>> getTasks() {

        List<TaskProjection> tasks = todo.findAllBy();

        if (tasks.isEmpty()) {
            return new TaskResponseDTO<>(
                    "Task not found",
                    Collections.emptyList()
            );
        }

        return new TaskResponseDTO<>(
                "Tasks found",
                tasks
        );
    }
    public TaskResponseDTO<TaskProjection> getTaskById(Integer id) {
        TaskProjection taskByid=todo.findProjectedById(id);
        TaskResponseDTO<TaskProjection> taskDTO=new TaskResponseDTO<>("Task retrived with id "+taskByid.getId(),taskByid);
        if (taskByid!=null){
            System.out.println(taskByid.getTitle());
            return taskDTO;
        }
        TaskResponseDTO<TaskProjection> taskNotFound=new TaskResponseDTO<>("Task retrived with id ",taskByid);

        return  taskNotFound;
    }

    // adding task

    public String addTask(TaskRequestDTO TaskData) {

        System.out.println("Adding task");
        System.out.println("Title: "+TaskData.getTitle());

        Tasks tasks=new Tasks(TaskData.getTitle(),TaskData.getDescription());
        Tasks savedTask=todo.save(tasks);

        System.out.println(tasks.getTitle());
        if(savedTask.getTitle()==null){
            return "Task is not added";
        }
        return "task added successfully"+savedTask.getTitle();

    }


    //update tasks data


    public String updateTaskData(@RequestBody TaskRequestDTO TaskData) {
        System.out.println("Updating task");
        Tasks task = todo.findById(TaskData.getId())
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(TaskData.getTitle());
        task.setDescription(TaskData.getDescription());
        Tasks updatedTask=todo.save(task);

        return "task updated successfully with id"+updatedTask.getId();

    }


    //updating status
    public String updateTaskStatus(@RequestBody TaskRequestDTO TaskData) {
        System.out.println("Updating task Status");
        Tasks task = todo.findById(TaskData.getId())
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setStatus(TaskData.getStatus());
        Tasks updatedTask=todo.save(task);

        return "task updated successfully with id"+updatedTask.getId();

    }

    //getting Tasks based on the status(deleting outdated tasks..)

    public TaskResponseDTO<List<TaskProjection>> getTaskByStatus(@RequestBody TaskRequestDTO TaskData) {
        List<TaskProjection> TData=todo.findByStatus(TaskData.getStatus());
        TaskResponseDTO<List<TaskProjection>>TaskByStatus= new TaskResponseDTO<>("Tasks are retrived",TData);
        System.out.println(TaskData.getStatus());
        if(TaskByStatus.getData().isEmpty()){
            return new TaskResponseDTO<List<TaskProjection>>("No data found",Collections.emptyList());
        }
        return TaskByStatus;


    }

    //deleting Tasks based on complete status...

    public String deleteOutdatedTask(TaskRequestDTO TaskData) {
        System.out.println(TaskData.getStatus());
        List<TaskProjection> tasks = todo.findByStatus(TaskData.getStatus());
        System.out.println(tasks);
        Date todayDate = new Date();


        if(tasks.size()!=0) {
            LocalDate today = LocalDate.now();

            for (TaskProjection task : tasks) {
                System.out.println("deleting task");
                System.out.println(task.getCreatedAt());
                LocalDate createdDate = task.getCreatedAt()
                        .toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate();

                if (createdDate.isBefore(today)) {


                    Tasks entity = todo.findById(task.getId())
                            .orElseThrow(() -> new RuntimeException("Task not found"));

                    todo.delete(entity);
                    return "Outdated task is deleted";

                }else{
                    return "no Outdated task found";
                }
            }
            return "Tasks deleted successfully";
        }

    return "Data not found";

    }
    // deleting task based on id and Title

    public String deleteById(TaskRequestDTO TData) {

        if (todo.existsById(TData.getId())) {
            todo.deleteById(TData.getId());
            return "Task deleted successfully";
        } else {
            return "Task not found";
        }

    }

}
