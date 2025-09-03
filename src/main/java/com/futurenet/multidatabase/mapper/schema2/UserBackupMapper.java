package com.futurenet.multidatabase.mapper.schema2;

import com.futurenet.multidatabase.model.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserBackupMapper {
  User getUserByUserId(Long userId);
}
