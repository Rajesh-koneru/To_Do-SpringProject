package com.example.ToDo.DTO;

public class TaskRequestDTO {
    private Integer id;
    private String title;
    private String description;
    private String status="pending";

    public TaskRequestDTO(Integer id, String title, String description, String status) {
        this.id=id;
        this.title=title;
        this.description=description;
        this.status=status;
    }
    public Integer getId() {
        return id;
    }


    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;

    }
    public String getStatus() {
        return status;
    }
}
