package com.diego.springcloud.msvc_clients.model;

import java.time.LocalDate;

public record User(
        Long id,
        String dni,
        String nombres,
        String apellidos,
        LocalDate nacimiento,
        int port
) { }

