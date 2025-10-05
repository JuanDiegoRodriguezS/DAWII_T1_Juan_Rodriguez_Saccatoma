package com.diego.springcloud.msvc_users.service;

import com.diego.springcloud.msvc_users.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    List<User> listar();

    Optional<User> porId(Long id);

    User guardar(User user);

    void eliminar(Long id);

    Optional<User> porDni(String dni);
}

