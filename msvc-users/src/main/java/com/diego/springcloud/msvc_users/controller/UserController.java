package com.diego.springcloud.msvc_users.controller;

import com.diego.springcloud.msvc_users.entity.User;
import com.diego.springcloud.msvc_users.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;
    @Value("${server.port}")
    private String port;

    @GetMapping
    public ResponseEntity<List<User>> listar() {
        List<User> users = userService.listar();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detalle(@PathVariable Long id) {
        Optional<User> userOpt = userService.porId(id);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody User user) {
        if (userService.porDni(user.getDni()).isPresent()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error: El DNI ya está registrado.");
        }

        User nuevoUsuario = userService.guardar(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@RequestBody User user, @PathVariable Long id) {
        Optional<User> userOpt = userService.porId(id);
        if (userOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        User userDb = userOpt.get();
        userDb.setDni(user.getDni());
        userDb.setNombres(user.getNombres());
        userDb.setApellidos(user.getApellidos());
        userDb.setNacimiento(user.getNacimiento());

        return ResponseEntity.status(HttpStatus.CREATED).body(userService.guardar(userDb));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Optional<User> userOpt = userService.porId(id);
        if (userOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        userService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/port")
    public ResponseEntity<String> obtenerPuerto() {
        return ResponseEntity.ok("Microservicio ejecutándose en el puerto: " + port);
    }
}
