package org.example.react_article_back.dao;

import org.example.react_article_back.dto.UserDto;

public interface UserDao {
    int insertUser(UserDto userDto);

    UserDto selectLoginUser(String userId);


}
