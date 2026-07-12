package com.manish.momentumOS.repository;

import com.manish.momentumOS.config.TaskStatus;
import com.manish.momentumOS.entity.TaskEntity;
import org.springframework.cglib.core.Local;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity,Long> {

    List<TaskEntity> findByDueDate(LocalDate dueDate);
//    SELECT *
//    FROM task
//    WHERE due_date = ?
    List<TaskEntity> findByDueDateAndStatusNot(LocalDate dueDate, TaskStatus status);
//    SELECT *
//    FROM task
//    WHERE due_date = ?
//    AND status <> ?

    long countByDueDate(LocalDate dueDate);

    long countByDueDateAndStatus(LocalDate dueDate,TaskStatus status);

    long countByDueDateAndStatusNot(LocalDate dueDate, TaskStatus status);
}
