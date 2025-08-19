package com.hypercell.orange.mff.intern.repository;

import com.hypercell.orange.mff.intern.domain.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepo {
    static List<User> users =  new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }
    public List<User> getUsers() {
        return users;
    }
    public User getUser(String username) {
        return users.stream().filter(u->u.getUsername().equals(username)).findFirst().orElse(null);
    }
}
