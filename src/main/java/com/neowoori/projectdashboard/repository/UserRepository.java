package com.neowoori.projectdashboard.repository;

import com.neowoori.projectdashboard.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long>{
}
