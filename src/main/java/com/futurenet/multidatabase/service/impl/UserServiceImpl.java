package com.futurenet.multidatabase.service.impl;

import com.futurenet.multidatabase.mapper.schema1.UserMapper;
import com.futurenet.multidatabase.mapper.schema2.UserBackupMapper;
import com.futurenet.multidatabase.model.User;
import com.futurenet.multidatabase.service.UserService;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
  private final UserMapper userMapper;
  private final UserBackupMapper userBackupMapper;

  @Override
  public List<User> getAllUsers() {
    return userMapper.getAllUsers();
  }

  @Override
  public User getUserByUserId(Long userId) {
    return userBackupMapper.getUserByUserId(userId);
  }
}
