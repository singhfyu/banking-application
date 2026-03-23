package com.singhfyu.banking.service;

import com.singhfyu.banking.entity.User;

public interface UserService {
    public void register(User user);
    public String login(String username, String password);

}
