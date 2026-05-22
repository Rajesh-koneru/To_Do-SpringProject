package com.example.ToDo.DTO;

public class TaskResponseDTO<T>{


    private String message;
    private T data;



    public TaskResponseDTO(String message, T data) {
        this.message = message;
        this.data = data;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }
    public void setData(T data) {
        this.data = data;
    }


}
