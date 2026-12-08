package com.htc.jobportal.service;

import java.util.List;

import com.htc.jobportal.entity.User;
import com.htc.jobportal.exception.UserNotFoundException;

public interface UserService {
	User createUser(User user);
    User getUserById(Long id);
//    User getUserById(Long id) throws UserNotFoundException;
    List<User> getAllUsers();
    User updateUser(Long id, User user);
    void deleteUser(Long id);
	

}
