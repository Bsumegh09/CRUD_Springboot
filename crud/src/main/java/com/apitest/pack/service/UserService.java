package com.apitest.pack.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.apitest.pack.repo.UserRepo;
import com.apitest.pack.model.User;

@Service
public class UserService {

    private final UserRepo repo;

    public UserService(UserRepo repo) {
        this.repo = repo;
    }

    public User createNew(User user) {
        return repo.save(user);
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public User getById(Long id) {
        return repo.findById(id)
                   .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public User updateUser(Long id, User updatedUser) {
        User existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(updatedUser.getName());
            existing.setEmail(updatedUser.getEmail());
            existing.setPhoneNo(updatedUser.getPhoneNo());
            existing.setJobRole(updatedUser.getJobRole());
            return repo.save(existing);
        }
        return null;
    }

    public String deleteUser(Long id) {
        repo.deleteById(id);
        return "User Deleted";
    }
}
