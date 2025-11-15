package com.example.justtest.Service.ServiceImpl;

import com.example.justtest.Entity.User;
import com.example.justtest.Mapper.UserMapper;
import com.example.justtest.Service.UserService;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    public String login(User user){
        User user1=userMapper.GetByPhone(user.getPhone());
        System.out.println("输入的密码："+user.getPassword());
        if(user1==null){
             return "用户名不存在";
        }else if(!user1.getPassword().equals(user.getPassword())){
            System.out.println("数据库查出的密码："+user1.getPassword());
            return "密码错误";
        }
        return "登录成功";
    }

    @Override
    public String register(User user) {
        userMapper.register(user);
        System.out.println("插入成功");
        return "ok";
    }

    public List<User> GetByPassword(String password){
        return userMapper.GetByPassword(password);

    }

    public List<User> queryAll(int pageNum,int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        return userMapper.queryAll();
    }

    @Override
    public String change(int id,String new_name) {
        userMapper.GetById(id,new_name);
        return "ok";
    }

    @Override
    public String delete(List<Integer> id) {
        if(userMapper.delete(id)) return "ok";
        else return "false";
    }

}
