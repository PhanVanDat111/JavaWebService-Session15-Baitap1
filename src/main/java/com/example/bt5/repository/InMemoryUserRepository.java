package com.example.bt5.repository;

import com.example.bt5.model.AppUser;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryUserRepository {

    private final ConcurrentHashMap<String, AppUser> users = new ConcurrentHashMap<>();

    public Optional<AppUser> findByUsername(String username) {
        return Optional.ofNullable(users.get(username));
    }

    public boolean existsByUsername(String username) {
        return users.containsKey(username);
    }

    public AppUser save(AppUser user) {
        users.put(user.username(), user);
        return user;
    }
}
