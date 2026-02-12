package com.health.mental.services;

import com.health.mental.entity.User;

public interface UserService
{
    public boolean addUser(User user);
    public User checkUser(String email, String password);
}
