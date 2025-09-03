package com.futurenet.multidatabase.mapper.schema1;

import com.futurenet.multidatabase.model.User;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
  List<User> getAllUsers();
}
