package com.diego.springcloud.msvc_users.service.impl;

import com.diego.springcloud.msvc_users.entity.User;
import com.diego.springcloud.msvc_users.repository.UserRepository;
import com.diego.springcloud.msvc_users.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private Environment environment; 

    @Override
    public List<User> listar() {
  
        return userRepository.findAll().stream().map(user -> {
            user.setPort(Integer.parseInt(environment.getProperty("local.server.port")));
            return user;
        }).collect(Collectors.toList());
    }

    @Override
    public Optional<User> porId(Long id) {
        return userRepository.findById(id).map(user -> {
            user.setPort(Integer.parseInt(environment.getProperty("local.server.port")));
            return user;
        });
    }

    @Override
    public User guardar(User user) {
        return userRepository.save(user);
    }

    @Override
    public void eliminar(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public Optional<User> porDni(String dni) {
        return userRepository.findByDni(dni).map(user -> {
            user.setPort(Integer.parseInt(environment.getProperty("local.server.port")));
            return user;
        });
    }
}
