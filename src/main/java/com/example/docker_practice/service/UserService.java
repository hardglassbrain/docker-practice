package com.example.docker_practice.service;

import lombok.RequiredArgsConstructor;
import com.example.docker_practice.model.User;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import com.example.docker_practice.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repo;

    @Cacheable(value = "users", key = "#id")
    public User getUser(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    @CacheEvict(value = "users", key = "#result.id")
    public User save(User u) {
        return repo.save(u);
    }

    @CacheEvict(value = "users", key = "#id")
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
