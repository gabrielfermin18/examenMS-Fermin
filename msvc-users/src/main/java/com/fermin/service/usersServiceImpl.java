package com.fermin.service;

import com.fermin.entity.users;
import com.fermin.repository.usersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class usersServiceImpl implements usersService{

    @Autowired
    private usersRepository users_Repository;
    @Autowired
    private Environment environment;
    @Override
    public List<users> allUsers() {
        return ((List<users>) users_Repository.findAll()).stream().map(users->{
            users.setPort(Integer.parseInt(environment.getProperty("local.server.port")));
            return users;
        }).collect(Collectors.toList());
    }
}
