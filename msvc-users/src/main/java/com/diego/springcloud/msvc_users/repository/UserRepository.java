package com.diego.springcloud.msvc_users.repository;

import com.diego.springcloud.msvc_users.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByDni(String dni);

    boolean existsByDni(String dni);
}

