package org.example.react_article_back.service.impl;

import org.example.react_article_back.dao.UserDao;
import org.example.react_article_back.dto.UserDto;
import org.example.react_article_back.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserDao userDao;

    @Override
    public int insertUser(UserDto userDto) {
        return userDao.insertUser(userDto);
    }

    @Override
    public UserDto login(String userId, String userPwd) {
        //1. 아이디로 사용자 조회
        UserDto user = userDao.selectLoginUser(userId);

        //2. 아이디가 없는 경우
        if(user == null){
            return null;
        }

        //3.비밀 번호 비교
        if(!userPwd.equals(user.getUserPwd())){
            return null;
        }
        //4.로그인 성공
        return user;
    }
}
