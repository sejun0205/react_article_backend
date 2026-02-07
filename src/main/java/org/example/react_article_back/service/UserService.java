package org.example.react_article_back.service;

import org.example.react_article_back.dto.UserDto;

public interface UserService {
    int insertUser(UserDto userDto);

    UserDto login(String userId, String userPwd);
}
