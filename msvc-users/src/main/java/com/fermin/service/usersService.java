package com.fermin.service;

import com.fermin.entity.users;
import com.fermin.repository.usersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

public interface usersService {
    List<users> allUsers();
}
