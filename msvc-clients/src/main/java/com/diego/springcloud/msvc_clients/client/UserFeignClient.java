package com.diego.springcloud.msvc_clients.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.diego.springcloud.msvc_clients.model.User;

@FeignClient(name = "msvc-users") 
public interface UserFeignClient {

    @GetMapping("/api/users")
    List<User> getUsers();

    @GetMapping("/api/users/{id}")
    User getUserById(@PathVariable Long id);
}
