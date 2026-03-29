package com.mycomp.taskmaster.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mycomp.taskmaster.model.Users;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<Users, Integer> {


    boolean existsByUserName(String user_name);
    List<Users> findByUserNameContaining( String userName);
    Users findByUserName(String userName);
    void deleteByUserName(String userName);

}
