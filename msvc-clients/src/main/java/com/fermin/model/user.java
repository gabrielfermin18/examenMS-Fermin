package com.fermin.model;

import java.util.Date;

public record user(
        Long id,
        String dni,
        String nombres,
        String apellidos,
        Date nacimiento,
        int port
) {
}
