package com.mycomp.taskmaster.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mycomp.taskmaster.model.Tasks;
import com.mycomp.taskmaster.model.Users;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepo extends JpaRepository<Tasks,Long> {
    List<Tasks> findByUser(Optional<Users> user);

    Optional<Tasks> findByTopicAndUser(String titleName, Users user);
}
