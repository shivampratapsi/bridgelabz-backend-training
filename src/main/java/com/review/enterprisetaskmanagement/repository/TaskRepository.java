package com.review.enterprisetaskmanagement.repository;

import com.review.enterprisetaskmanagement.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long > {


}
