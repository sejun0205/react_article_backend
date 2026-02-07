package org.example.react_article_back.dao.impl;

import org.apache.ibatis.session.SqlSession;
import org.example.react_article_back.dao.UserDao;
import org.example.react_article_back.dto.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class userDaoImpl implements UserDao {
    @Autowired
    private SqlSession sqlSession;

    @Override
    public int insertUser(UserDto userDto) {
        return sqlSession.insert("board.insertUser", userDto); // 회원 가입
    }

    @Override
    public UserDto selectLoginUser(String userId) {
        return sqlSession.selectOne("board.selectLoginUser", userId);
    }
}
