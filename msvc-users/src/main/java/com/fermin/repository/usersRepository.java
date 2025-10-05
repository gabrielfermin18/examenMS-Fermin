package com.fermin.repository;

import com.fermin.entity.users;
import org.springframework.data.repository.CrudRepository;

public interface usersRepository extends CrudRepository<users, Long> {
}
