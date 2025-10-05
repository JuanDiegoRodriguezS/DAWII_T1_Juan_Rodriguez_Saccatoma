package com.diego.springcloud.msvc_clients.service.impl;

import com.diego.springcloud.msvc_clients.client.UserFeignClient;
import com.diego.springcloud.msvc_clients.model.Client;
import com.diego.springcloud.msvc_clients.model.User;
import com.diego.springcloud.msvc_clients.service.ClientService;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ClientServiceImpl implements ClientService {

    private final UserFeignClient userFeignClient;
    private final SecureRandom random = new SecureRandom();

    public ClientServiceImpl(UserFeignClient userFeignClient) {
        this.userFeignClient = userFeignClient;
    }

    @Override
    public List<Client> findAll() {
        List<User> users = userFeignClient.getUsers();
        return users.stream()
                .map(this::toClient)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Client> findById(Long id) {
        try {
            User user = userFeignClient.getUserById(id);
            return Optional.ofNullable(user).map(this::toClient);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    private Client toClient(User u) {
        String usuario = ((u.nombres() == null ? "" : u.nombres()) + "." + (u.apellidos() == null ? "" : u.apellidos()))
                .toLowerCase(Locale.ROOT)
                .replaceAll("\\s+", ".");
        String contrasenia = generarContrasenia();
        return new Client(
                u.id(),
                u.dni(),
                u.nombres(),
                u.apellidos(),
                usuario,
                contrasenia,
                u.port()
        );
    }

    private String generarContrasenia() {
        byte[] bytes = new byte[8];
        random.nextBytes(bytes);
        String pwd = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        return pwd.length() > 8 ? pwd.substring(0, 8) : pwd;
    }
}
