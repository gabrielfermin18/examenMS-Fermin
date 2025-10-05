package com.fermin.model;

import java.util.Date;

public record client(
        Long id,
        String dni,
        String nombres,
        String apellidos,
        String usuario,
        String contrasenia,
        int port
) {
}
