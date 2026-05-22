package com.example.ToDo.Repository;


import com.example.ToDo.Entities.Tasks;
import com.example.ToDo.Projections.TaskProjection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface todoRepository extends JpaRepository<Tasks,Integer> {

    TaskProjection findProjectedById(Integer id);
    List<TaskProjection> findByStatus(String status);
    List<TaskProjection> findAllBy();
    Boolean deleteByStatus(String status);


}
