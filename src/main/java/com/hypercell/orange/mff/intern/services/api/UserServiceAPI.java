package com.hypercell.orange.mff.intern.services.api;

import com.hypercell.orange.mff.intern.domain.User;

import java.util.List;

public interface UserServiceAPI {
    User getUser(String username);
    List<User> getUsers();
    void addUser(User user);
    void deleteUser(String username);
    void updateUser(User user);
}
