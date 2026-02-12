package com.health.mental.services;

import com.health.mental.entity.User;
import com.health.mental.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class UserServiceImpl implements UserService
{
    @Autowired
    private UserRepo ur;

    @Override
    public boolean addUser(User user)
    {
        try {
            ur.save(user);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    public User checkUser(String email, String password)
    {
        User validUser= ur.findByEmail(email);
        if(validUser!=null && validUser.getPassword().equals(password))
            return validUser;
        return null;
    }
}
