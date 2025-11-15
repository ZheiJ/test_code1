package com.example.justtest.Service;

import com.example.justtest.Entity.User;

import java.util.List;

public interface UserService {
    String login(User user);
    String register(User user);
    List<User> GetByPassword(String password);
    String change (int id,String new_name);

    List<User> queryAll(int pageNum,int pageSize);
    String delete(List<Integer> id);
}
