package com.waste.service;

import com.waste.entity.*;
import com.waste.repository.EntityDetails;

public class UserService {

    public boolean register(User user) 
    {
        EntityDetails.users.add(user);
        return true;
    }
    public User login(String username, String password) 
    {
        return EntityDetails.users.stream()
                .filter(u -> u.getUserName().equals(username) && u.getPassword().equals(password))
                .findFirst().orElse(null);
    }
}