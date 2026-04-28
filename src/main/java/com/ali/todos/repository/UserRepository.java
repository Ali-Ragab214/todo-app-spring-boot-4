package com.ali.todos.repository;

import com.ali.todos.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

//@Repository is optional here when we use JpaRepository, but it's a good practice to annotate it for clarity and to enable component scanning.
@Repository
public interface UserRepository extends JpaRepository<User,Long > {
    Optional<User> findByEmail(String username);

}
