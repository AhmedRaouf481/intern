package com.hypercell.orange.mff.intern.services.impl;

import com.hypercell.orange.mff.intern.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.hypercell.orange.mff.intern.repository.UserRepo;
import com.hypercell.orange.mff.intern.services.api.UserServiceAPI;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserServiceAPI {

    private final UserRepo userRepo;


    @Override
    public User getUser(String username) {
         Optional<User> user =  userRepo.findByUsername(username);
         if(user.isPresent()){
             return user.get();
         }
         else {
             return null;
         }

    }

    @Override
    public List<User> getUsers() {
        return userRepo.findAll();
    }

    @Override
    public void addUser(User user) {
        userRepo.save(user);
    }

    @Override
    public void deleteUser(String username) {

    }

    @Override
    public void updateUser(User user) {

    }
}
