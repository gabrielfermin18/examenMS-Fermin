package com.fermin.client;

import com.fermin.model.user;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "msvc-users")
public interface userFeignCLient {
    @GetMapping("/api/users")
    List<user> allUsers();

}
