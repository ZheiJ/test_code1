package com.example.justtest.Controller;

import com.example.justtest.Entity.User;
import com.example.justtest.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/login")
    public String login(@RequestBody User user){
        return userService.login(user);
    }

    @GetMapping("/register")
    public String register(@RequestBody User user){
        return userService.register(user);
    }

    @GetMapping("/find")
    public List<User> GetByPassword(@RequestParam String password){
        return userService.GetByPassword(password);
    }

    @GetMapping("/data")
    public List<User> queryAll(@RequestParam (defaultValue = "1") int pageNum,
                               @RequestParam(defaultValue = "10") int pageSize){
        return userService.queryAll(pageNum,pageSize);
    }
    //根据id修改nick_name
    @PostMapping("/data/change/{id}")
    public String change(@PathVariable int id,@RequestParam String new_name){
        return userService.change(id,new_name);
    }

    @PostMapping("/delete")
    public String delete(@RequestBody List<Integer> id){
        return userService.delete(id);
    }
}
