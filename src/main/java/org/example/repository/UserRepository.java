package org.example.repository;

import org.example.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository  // 可加可不加，Spring Boot 会自动扫描接口
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

}
