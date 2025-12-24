package com.yyguo.quiz.service;

import com.yyguo.quiz.model.user.PageBean;
import com.yyguo.quiz.model.Result;
import com.yyguo.quiz.model.user.User;

import java.util.List;

public interface UserService {

    //add user to mysql
    public Result saveUser(String username, String password, String checkpassword, String role);

    public boolean deleteUserById(Long id);
    public boolean deleteUserByName(String username);

    PageBean page(Integer page, Integer pageSize);

    public List<User> findByName(String keyword);

    boolean updateUser(User user);

    public User login(String username, String password);
}
