package com.futurenet.multidatabase.service;

import com.futurenet.multidatabase.model.User;
import java.util.List;

public interface UserService {

  List<User> getAllUsers();

  User getUserByUserId(Long userId);
}
