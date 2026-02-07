package org.example.react_article_back.dao.impl;

import org.apache.ibatis.session.SqlSession;
import org.example.react_article_back.dao.BoardDao;
import org.example.react_article_back.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class BoardDaoImpl implements BoardDao {
    @Autowired
    private SqlSession sqlSession;


    @Override
    public int insertBoard(BoardDto boardDto) {
        return sqlSession.insert("board.insertBoard", boardDto);
    }

    @Override
    public List<BoardListDto> selectBoardList() {
        return sqlSession.selectList("board.selectBoardList");
    }

    @Override
    public BoardDetailDto selectBoardDetail(int boardBno) {
        return sqlSession.selectOne("board.selectBoardDetail",boardBno);
    }

    @Override
    public int updateBoard(BoardUpdateRequestDto boardUpdateRequestDto) {
        return sqlSession.update("board.updateBoard", boardUpdateRequestDto);
    }

    @Override
    public int deleteBoard(int boardBno, int userBno) {
        Map<String,Object> param = new HashMap<>();
        param.put("boardBno", boardBno);
        param.put("userBno", userBno);
        return sqlSession.delete("board.deleteBoard", param);
    }



}
