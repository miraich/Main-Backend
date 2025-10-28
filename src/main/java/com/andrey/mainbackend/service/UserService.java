package com.andrey.mainbackend.service;


import com.andrey.mainbackend.model.User;

import java.util.UUID;

public interface UserService {
    User save(User user);

    User create(User user);

    User findById(UUID id);

    User getByUsername(String username);

    boolean existsByName(String name);
}
