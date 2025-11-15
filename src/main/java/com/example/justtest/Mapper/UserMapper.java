package com.example.justtest.Mapper;

import com.example.justtest.Entity.User;
import com.example.justtest.Service.UserService;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Mapper

public interface UserMapper {

    @Select("select password from tb_user where phone=#{phone}")
    public User GetByPhone(String phone);

    public void register(User user);

    @Select("select *from tb_user where password=#{password}")
    public List<User> GetByPassword(String password);

    @Select("select * from tb_user")
    List<User> queryAll();

    @Update("UPDATE tb_user SET nick_name = #{new_name} WHERE id = #{id}")
    int GetById(int id,String new_name);
}
