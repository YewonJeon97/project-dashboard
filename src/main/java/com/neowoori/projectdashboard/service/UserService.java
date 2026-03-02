package com.neowoori.projectdashboard.service;

import com.neowoori.projectdashboard.domain.User;
import com.neowoori.projectdashboard.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor // 생성자 자동생성, Repository 자동 주입
public class UserService {

    private final UserRepository userRepository;

    public Page<User> getUsers(Pageable pageable){

        Pageable sortedPageable = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                Sort.by("name").ascending()
        );

        return userRepository.findAll(sortedPageable);
    }
}
