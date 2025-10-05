package com.fermin.service.impl;

import com.fermin.client.userFeignCLient;
import com.fermin.model.client;
import com.fermin.model.user;
import com.fermin.service.clientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class clientServiceImpl implements clientService {
    @Autowired
    private userFeignCLient userFeignCLient;
    private static final String CHAR_POOL = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int PASSWORD_LENGTH = 8;
    @Override
    public List<client> findAllClients() {
        List<user> users = userFeignCLient.allUsers();

        return users.stream()
                .map(this::mapToClient)
                .collect(Collectors.toList());
    }
    private client mapToClient(user u) {
        String username = generateUsername(u.nombres(), u.apellidos());
        String password = generateRandomPassword();

        return new client(
                u.id(),
                u.dni(),
                u.nombres(),
                u.apellidos(),
                username,
                password,
                u.port()
        );
    }

    private String generateUsername(String nombres, String apellidos) {
        String nom = nombres.trim().toLowerCase(Locale.ROOT).replaceAll("\\s+", "");
        String ape = apellidos.trim().toLowerCase(Locale.ROOT).replaceAll("\\s+", "");
        return nom + "." + ape;
    }

    private String generateRandomPassword() {
        Random random = new SecureRandom();
        StringBuilder sb = new StringBuilder(PASSWORD_LENGTH);
        for (int i = 0; i < PASSWORD_LENGTH; i++) {
            sb.append(CHAR_POOL.charAt(random.nextInt(CHAR_POOL.length())));
        }
        return sb.toString();
    }
}
