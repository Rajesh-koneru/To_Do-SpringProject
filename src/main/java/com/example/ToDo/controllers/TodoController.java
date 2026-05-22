package com.example.ToDo.controllers;


import com.example.ToDo.DTO.TaskRequestDTO;
import com.example.ToDo.DTO.TaskResponseDTO;
import com.example.ToDo.Projections.TaskProjection;
import com.example.ToDo.services.TodoService;
import org.springframework.scheduling.config.Task;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/v1/todo")
public class TodoController {


    TodoService todoService;
    public TodoController(TodoService todoService) {                 // constructor injection
        this.todoService = todoService;
    }
    @PostMapping("/addtask")
    public String AddTask(@RequestBody TaskRequestDTO tasks){
            String response=todoService.addTask(tasks);
            System.out.println(response);
            return response;
    }

    @GetMapping("/gettask/{id}")
    public TaskResponseDTO<TaskProjection> getTask(@PathVariable Integer id){
        TaskResponseDTO<TaskProjection> response=todoService.getTaskById(id);
        System.out.println(response.getMessage());
        System.out.println(response.getData());
        return response;
    }
    @GetMapping("/gettask/all")
    public TaskResponseDTO<List<TaskProjection>> getAllTasks() {

        TaskResponseDTO<List<TaskProjection>> response = todoService.getTasks();

        System.out.println(response.getMessage());
        System.out.println(response.getData());

        return response;
    }

    @PutMapping("/task/update/data")
    public String updateTaskData(@RequestBody TaskRequestDTO TaskData) {

        String Response=todoService.updateTaskData(TaskData);
        System.out.println(Response);
        return Response;
    }
    @PutMapping("/task/update/status")
    public String updateTaskStatus(@RequestBody TaskRequestDTO TaskData) {

        String Response=todoService.updateTaskStatus(TaskData);
        System.out.println(Response);
        return Response;
    }

    @GetMapping("/gettask/status")
    public TaskResponseDTO<List<TaskProjection>> getTaskByStatusController(@RequestBody TaskRequestDTO TaskData) {

        TaskResponseDTO<List<TaskProjection>> reponse=todoService.getTaskByStatus(TaskData);
        System.out.println(reponse.getMessage());
        return reponse;
    }

    @DeleteMapping("/Task/delete/status")
    public String deleteTaskByStatus(@RequestBody TaskRequestDTO TaskData) {
        String Response=todoService.deleteOutdatedTask(TaskData);
        System.out.println(Response);
        return Response;
    }
    @DeleteMapping("/Task/delete/id")
    public String deleteTaskById(@RequestBody TaskRequestDTO TaskData) {
        String Response=todoService.deleteById(TaskData);
        System.out.println(Response);
        return Response;
    }


}
