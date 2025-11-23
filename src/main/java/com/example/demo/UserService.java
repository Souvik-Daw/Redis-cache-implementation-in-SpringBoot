package com.example.demo;
import java.util.*;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final List<User> users = new ArrayList<>();

    // Create
    public User createUser(User user) {
        users.add(user);
        return user;
    }

    // Read with Redis cache
    @Cacheable(value = "users", key = "#id")
    //@Cacheable(value = "users", key = "#id", condition = "#id > 100")
    public User getUser(Integer id) {
        System.out.println("❗ Fetching user from in-memory array...");
        return users.stream()
                    .filter(u -> u.getId().equals(id))
                    .findFirst()
                    .orElse(null);
    }

    // Update
    @CachePut(value = "users", key = "#user.id")
    public User updateUser(User user) {
        users.removeIf(u -> u.getId().equals(user.getId()));
        users.add(user);
        return user;
    }

    // Delete
    @CacheEvict(value = "users", key = "#id")
    public void deleteUser(Integer id) {
        users.removeIf(u -> u.getId().equals(id));
    }

    // List all users (not cached here for simplicity)
    public List<User> getAllUsers() {
        return users;
    }
}
