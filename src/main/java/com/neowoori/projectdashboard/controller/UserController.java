package com.neowoori.projectdashboard.controller;

import com.neowoori.projectdashboard.domain.User;
import com.neowoori.projectdashboard.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @GetMapping
    public Page<User> getUsers(Pageable pageable){
        return userService.getUsers(pageable);
    }
}
