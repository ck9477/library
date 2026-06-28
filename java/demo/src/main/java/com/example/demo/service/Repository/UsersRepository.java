package com.example.demo.service.Repository;
import  com.example.demo.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepository extends JpaRepository<Users,Long>{
    Users getUserByPassword(String password,String userName);

}
