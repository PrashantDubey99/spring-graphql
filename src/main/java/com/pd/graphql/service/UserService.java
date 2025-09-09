package com.pd.graphql.service;

import com.pd.graphql.entity.User;
import com.pd.graphql.helper.ExceptionHelper;
import com.pd.graphql.repository.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    UserDao userDao;

    public User createUser(User user){
        return userDao.save(user);
    }
    public List<User> findAll(){
        return userDao.findAll();
    }
    public User findUserById(Long userId){
        return userDao.findById(userId).orElseThrow(ExceptionHelper::throwRuntimeException);
    }
    public boolean deleteUser(Long userId){
        User user = userDao.findById(userId).orElseThrow(ExceptionHelper::throwRuntimeException);
        userDao.delete(user);
        return true;
    }
}
