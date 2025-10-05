package com.diego.springcloud.msvc_clients.controller;

import com.diego.springcloud.msvc_clients.model.Client;
import com.diego.springcloud.msvc_clients.service.ClientService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService clientService;

    @Value("${server.port}")
    private String port;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public List<Client> listar() {
        return clientService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Client> detalle(@PathVariable Long id) {
        return clientService.findById(id);
    }

    @GetMapping("/port")
    public String obtenerPuerto() {
        return "Microservicio CLIENTS ejecutándose en el puerto: " + port;
    }
}

